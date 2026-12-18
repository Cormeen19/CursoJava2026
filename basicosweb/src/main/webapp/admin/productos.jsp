<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProductoJ"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/includes/cabecera.jsp" %>

	<a href="admin/obtenerproductos.jsp" target="_blank"
		style="padding: 8px 15px; margin-right:1%; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px;">
		Obtener todos los productos </a>
	<a href="admin/obtenerproductoid.jsp" target="_blank"
		style="padding: 8px 15px; margin-right:1%; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px;">
		Obtener producto por id </a>
	<a href="admin/eliminarproducto.jsp" target="_blank"
		style="padding: 8px 15px; margin-right:1%; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px;">
		Eliminar un producto </a>
	<a href="admin/modificarproducto.jsp" target="_blank"
		style="padding: 8px 15px; margin-right:1%; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px;">
		Modificar un producto </a>
	<a href="admin/insertarproducto.jsp" target="_blank"
		style="padding: 8px 15px; margin-right:1%; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px;">
		Insertar un producto </a>
<%@ include file="/WEB-INF/includes/pie.jsp" %>