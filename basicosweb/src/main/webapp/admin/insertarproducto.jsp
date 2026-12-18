<%@page import="java.math.BigDecimal"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProductoJ"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insertar Producto</title>
</head>
<body>
	<%
	DaoProductoJ dao = Fabrica.fabricar("dao.producto");
	String aviso = "";
	
	if (request.getParameter("insertar") != null){
		// se ha pulsado insertar
		String nombre = request.getParameter("nombre");
		String precioStr = request.getParameter("precio");
		
		if (nombre == null || nombre.trim().isEmpty()){
			aviso = "<p style='color:red'>El nombre no puede estar vacío</p>";
		}else if (precioStr == null || precioStr.trim().isEmpty()){
			aviso = "<p style='color:red'>Introduce un precio</p>";
		}else{
			try{
				Producto p = new Producto();
				p.setNombre(nombre.trim());
				p.setPrecio(new BigDecimal(precioStr.trim().replace(",", ".")));
				
				dao.insertar(p);
				aviso = "<p style='color:green'>Producto insertado correctamente</p>";
			}catch (NumberFormatException e){
				aviso = "<p style='color:red'>El precio no es un número válido</p>";
			}catch (Exception e){
				aviso = "<p style='color:red'>Error al insertar el producto</p>";
                e.printStackTrace();
			}
		}
	}
	
	%>
	
	<%= aviso %>
	
	<form action="" method="post">
    Nombre: <input type="text" name="nombre"><br><br>
    Precio: <input type="text" name="precio"><br><br>
    <button type="submit" name="insertar">Insertar</button>
</form>
</body>
</html>