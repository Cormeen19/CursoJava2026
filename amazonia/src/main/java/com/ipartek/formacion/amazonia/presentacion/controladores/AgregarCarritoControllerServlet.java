package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Carrito;
import com.ipartek.formacion.amazonia.modelos.Carrito.Linea;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class IndexControllerServlet
 */
@WebServlet("/carrito/agregar")
public class AgregarCarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la informacion de la peticion
		HttpSession session = request.getSession();
		Carrito carrito = (Carrito) session.getAttribute("carrito");
		
		String sId = request.getParameter("id");
		String sCantidad = request.getParameter("cantidad");
		
		try {
			// Convertir los datos que lo necesitan 
			Long id = Long.parseLong(sId);
			int cantidad = Integer.parseInt(sCantidad);
			
			if (cantidad <= 0) {
				//cantidad invalida: vuelta a la ficha del producto
				response.sendRedirect(request.getContextPath() + "/producto?id=" + id + "&error=cantidad");
				return;
			}
			
			// Crear modelos basados en esos datos
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Optional<Producto> producto = dao.obtenerPorId(id);
			
			if (producto.isEmpty()) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			
			//Crear modelo para la siguiente vista 
			
			// Ejecutar la logica de negocio
			carrito.agregarCantidadConcreta(producto.get(), cantidad);
			
			//Mostrar la siguiente vista 
			response.sendRedirect(request.getContextPath() + "/carrito");
			
		}catch (Exception e) {
			// Ocurre si la "cantidad" viene vacia o con letras 
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Datos invalidos");
		}
	}

}
