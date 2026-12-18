<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProductoJ"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Eliminar Producto</title>
</head>
<body>
	<%
	DaoProductoJ dao = Fabrica.fabricar("dao.producto");
	
	%>
	
	<form action="" method="post">
		<input type="number" name="ID">
		<button type="submit">Enviar</button>
	</form>
	
	<%
	if ("POST".equalsIgnoreCase(request.getMethod())){
		String valor = request.getParameter("ID");
		if (valor != null && !valor.trim().isEmpty()){
			long id = Long.parseLong(valor);
			dao.borrar(id);
			out.println("Se ha eliminado el producto correctamente");
		}else{
			out.println("Error al eliminar el producto");
		}
	}
	
	
	
	%>
</body>
</html>