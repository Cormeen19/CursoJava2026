<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp" %>

<form action="cliente" method="post">
	<input type="hidden" name="email" value="${usuario.email}">
	<input type="hidden" name="id" value="${cliente.id}">
	<input name="nombre" value="${cliente.nombre}" placeholder="Nombre"> 
	<input name="apellidos" value="${cliente.apellidos}" placeholder="Apellidos">
	<input name="nif" value="${cliente.nif}" placeholder="NIF">

	<button>Guardar datos de cliente</button>
</form>


<%@ include file="/WEB-INF/vistas/includes/pie.jsp" %>