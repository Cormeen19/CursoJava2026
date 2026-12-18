package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoUsuario;
import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registro")
public class RegistroControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("/WEB-INF/vistas/registro.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//Recoger la informacion de la peticion
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		//Crear modelos basados en esos datos
		Usuario registroForm = new Usuario(null,email,password);
		
		//Ejecutar la logica de negocio 
		DaoUsuario dao = Fabrica.fabricar("dao.usuario");
		
		Usuario registroUsuario = dao.insertar(registroForm);
		
		if (registroUsuario !=null) {
			System.out.println("Ya existe un usuario con esas credenciales");
			
			response.sendRedirect(request.getContextPath() + "/login");
		}else {
			System.out.println("Ya existe un usuario con esas credenciales");
			response.sendRedirect(request.getContextPath() + "/registro");
		}
		
	}

}
