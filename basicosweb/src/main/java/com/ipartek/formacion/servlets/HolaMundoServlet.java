package com.ipartek.formacion.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hola")
public class HolaMundoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String nombre = request.getParameter("nombre");
		
		
		
		response.setContentType("text/html");
		response.getWriter().printf("""
				<!DOCTYPE html>
				<html>
				<head>
					<meta charset="UTF-8">
					<title>Prueba</title>
				</head>
				<body>
					<h1>Hola %s</h1>
				</body>
				</html>
				""", nombre == null ? "desconocido" : nombre.toUpperCase());
	}

}
