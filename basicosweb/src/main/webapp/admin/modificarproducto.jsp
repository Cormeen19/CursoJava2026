<%@page import="java.util.Optional"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProductoJ"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modificar producto</title>
</head>
<body>
	<%
    DaoProductoJ dao = Fabrica.fabricar("dao.producto");
    String aviso = "";
	boolean editando = false;
    
    if (request.getParameter("guardar") != null) {
        // ---------- ESTADO 3: guardar los cambios ----------
        try {
            long id = Long.parseLong(request.getParameter("id"));
            String nombre = request.getParameter("nombre");
            double precio = Double.parseDouble(request.getParameter("precio").replace(",", "."));

            Producto p = new Producto();
            p.setId(id);
            p.setNombre(nombre.trim());
            p.setPrecio(precio);

            dao.modificar(p);          // <-- ajusta al nombre real de tu interfaz
            aviso = "<p style='color:green'>Producto actualizado correctamente</p>";
        } catch (NumberFormatException e) {
            aviso = "<p style='color:red'>Datos no válidos</p>";
        }

    } else if (request.getParameter("buscar") != null) {
        // ---------- ESTADO 2: buscar por id ----------
        String id = request.getParameter("ID");

        if (id != null && !id.trim().isEmpty()) {
            try {
                Optional<Producto> opt = dao.obtenerPorId(Long.parseLong(id.trim()));  // <-- ajusta nombre
                
                if (opt.isPresent()){
                	Producto p = opt.get();
                    editando = true;
                    // El producto existe: mostramos el formulario de edición
                
%>
                    <h2>Editando producto <%= p.getId() %></h2>
                    <form action="" method="post">
                        <input type="hidden" name="id" value="<%= p.getId() %>">
                        Nombre: <input type="text" name="nombre" value="<%= p.getNombre() %>"><br><br>
                        Precio: <input type="text" name="precio" value="<%= p.getPrecio() %>"><br><br>
                        <button type="submit" name="guardar">Guardar</button>
                    </form>
<%
                } else {
                    aviso = "<p style='color:red'>No existe ningún producto con el id " + id + "</p>";
                }
            } catch (NumberFormatException e) {
                aviso = "<p style='color:red'>El id debe ser un número</p>";
            }
        } else {
            aviso = "<p style='color:red'>Introduce un id</p>";
        }
    }
%>

<%= aviso %>

<!-- ---------- ESTADO 1: búsqueda (siempre visible) ---------- -->
<% if (!editando){ %>
<form action="" method="post">
    <input type="number" name="ID">
    <button type="submit" name="buscar">Buscar</button>
</form>
<% } %>

</body>
</html>