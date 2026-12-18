package com.ipartek.formacion.amazonia.presentacion.acciones;

import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Carrito;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CarritoAccion {
	@Ruta("/carrito")
	public String carrito(ControladorFrontalParametros cfp) {

		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad");
		String op = cfp.getParametro("op");

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (op != null) {
			switch (op) {
			case "eliminar" -> carrito.eliminarLinea(id);
			case "vaciar" -> cfp.sesionSalida().put("carrito", new Carrito());
			}
		}

		if (id != null && cantidad != null) {

			carrito.setCantidad(id, cantidad);
		}

		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		return "carrito";
	}

	@Ruta("/carrito/agregar")
	public String agregar(ControladorFrontalParametros cfp) {
		// Recoger la informacion de la peticion
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);

		// Convertir los datos que lo necesitan

		// Crear modelos basados en esos datos

		// Crear modelo para la siguiente vista
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Optional<Producto> producto = dao.obtenerPorId(id);
		// Ejecutar la logica de negocio
		carrito.agregarCantidadConcreta(producto.get(), cantidad);

		// Mostrar la siguiente vista
		return "redirect:/carrito";

	}
}
