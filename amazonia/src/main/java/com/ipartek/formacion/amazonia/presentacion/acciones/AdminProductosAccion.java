package com.ipartek.formacion.amazonia.presentacion.acciones;

import java.math.BigDecimal;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalException;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class AdminProductosAccion {
	@Ruta("/admin/productos")
	public String productos(ControladorFrontalParametros cfp) {
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Iterable<Producto> productos = dao.obtenerTodos();

		cfp.modeloSalida().put("productos", productos);
		return "/admin/productos/index";
	}

	@Ruta("/admin/productos/borrar")
	public String borrarProducto(ControladorFrontalParametros cfp) {
		Long id = cfp.getParametroLong("id");
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		dao.borrar(id);
		return "redirect:/admin/productos";
	}

	@Ruta(value = "/admin/productos/formulario", metodo = TipoMetodo.POST)
	public String formularioProductosPost(ControladorFrontalParametros cfp) {
		Long id = cfp.getParametroLong("id");
		String nombre = cfp.getParametro("nombre");
		BigDecimal precio = cfp.getParametroBigDecimal("precio");
		Producto producto = new Producto(id, nombre, precio);
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		if (id == null) {
			dao.insertar(producto);
		}else {
			dao.modificar(producto);
		}
		return "redirect:/admin/productos";
	}

	@Ruta("/admin/productos/formulario")
	public String formularioProductos(ControladorFrontalParametros cfp) {
		Long id = cfp.getParametroLong("id");

		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Optional<Producto> producto = dao.obtenerPorId(id);
			
			if(producto.isEmpty()) {
				throw new ControladorFrontalException("No se ha encontrado ningun producto con el  id " + id);
			}
			cfp.modeloSalida().put("producto", producto.get());
		}
		return "/admin/productos/formulario";
	}
}
