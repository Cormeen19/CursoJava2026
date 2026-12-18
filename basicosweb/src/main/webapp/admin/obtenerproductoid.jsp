<%@page import="java.util.Optional"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProductoJ"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Obtener productos por id</title>
</head>
<body>
	<style>
table {
	border-collapse: collapse;
	margin-top: 20px;
}

th, td {
	border: 1px solid #333;
	padding: 6px 10px;
}


</style>
	<%
	DaoProductoJ dao = Fabrica.fabricar("dao.producto");
	String valor = request.getParameter("ID");
	%>

	<form action="" method="post">
		<input type="number" name="ID">
		<button type="submit">Buscar</button>
	</form>

	<%
	if (valor != null && !valor.trim().isEmpty()) {
		try {
			long id = Long.parseLong(valor);
			Optional<Producto> opt = dao.obtenerPorId(id);

			if (opt.isPresent()) {
		Producto p = opt.get();
	%>
	<table border="1">
		<tr>
			<th>Id</th>
			<th>Nombre</th>
			<th>Precio</th>
		</tr>
		<tr>
			<td><%=p.getId()%></td>
			<td><%=p.getNombre()%></td>
			<td><%=p.getPrecio()%> €</td>
		</tr>
		<%
		} else {
		%>
		<p>
			No existe ningún producto con el id
			<%=valor%></p>
		<%
		}
		} catch (NumberFormatException e) {
		%>
		<p>El id debe ser un número entero</p>
		<%
		}
		}
		%>
	
</body>
</html>