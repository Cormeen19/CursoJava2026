<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProductoJ"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/includes/cabecera.jsp" %>
<fmt:setLocale value="es_ES" />
<%
DaoProductoJ dao = Fabrica.fabricar("dao.producto");
request.setAttribute("productos", dao.obtenerTodos());
%>


	<style>
table {
	border-collapse: collapse;
}

th, td {
	border: 1px solid #333;
	padding: 6px 10px;
}

.col-id {
	width: 90px;
	text-align: center;
}
</style>
	
		<table border="1">
			<tr>
				<th>Id</th>
				<th>Nombre</th>
				<th>Precio</th>
			</tr>
			<c:forEach items="${productos}" var="p">
			<tr>
				<td class="col-id">${p.id}</td>
				<td>${p.nombre}</td>
				<td><fmt:formatNumber type="currency" value="${p.precio}"></fmt:formatNumber></td>
	
			</tr>
			</c:forEach>
		</table>
	
<%@ include file="/WEB-INF/includes/pie.jsp" %>

