package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Carrito;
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
@WebServlet("/carrito")
public class CarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String op = request.getParameter("op");
		HttpSession sesion = request.getSession();
		Carrito carrito = (Carrito) sesion.getAttribute("carrito");
		if ("eliminar".equals(op)) {
			Long idProducto = Long.valueOf(request.getParameter("id"));

			if (carrito != null) {
				carrito.eliminarLinea(idProducto);
				sesion.setAttribute("carrito", carrito);
			}
		} else if ("vaciar".equals(op) && carrito != null) {
			carrito.vaciarCarrito();
			sesion.setAttribute("carrito",carrito);
		}
		// Recoger la informacion de la peticion
		// Convertir los datos que lo necesitan
		// Crear modelos basados en esos datos
		// Ejecutar la logica de negocio
		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/carrito.jsp").forward(request, response);
	}

}
