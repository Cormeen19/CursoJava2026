package com.ipartek.formacion.amazonia.presentacion.controladores;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

/**
 * Servlet implementation class IndexControllerServlet
 */
@WebServlet("/index")
public class IndexControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la informacion de la peticion
		// Convertir los datos que lo necesitan
		// Crear modelos basados en esos datos
		// Ejecutar la logica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Iterable<Producto> productos = dao.obtenerTodos();
		
		// Crear modelo para la siguiente vista
		request.setAttribute("productos", productos);
		
		//Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/index.jsp").forward(request, response);
	}

}
