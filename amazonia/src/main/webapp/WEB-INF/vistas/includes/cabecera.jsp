<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia</title>
<base href="${pageContext.request.contextPath}/cf/">
<link rel="stylesheet" href="../css/amazonia.css">
</head>
<body>

	<h1>Amazonia</h1>


	<ul>
    <li><a href="">Principal</a></li>
    <li><a href="carrito">Carrito</a></li>

    <c:if test="${sessionScope.usuario != null}">
        <%-- Si el cliente tiene nombre se muestra el nombre, si no, el email --%>
        <c:choose>
            <c:when test="${sessionScope.usuario.cliente.isPresent() and not empty sessionScope.usuario.cliente.get().nombre}">
                <li>${sessionScope.usuario.cliente.get().nombre}</li>
            </c:when>
            <c:otherwise>
                <li>${sessionScope.usuario.email}</li>
            </c:otherwise>
        </c:choose>

        <%-- El enlace "Datos cliente" solo se muestra si faltan los datos --%>
        <c:if test="${not sessionScope.usuario.cliente.isPresent() or empty sessionScope.usuario.cliente.get().nombre}">
            <li><a href="cliente">Datos cliente</a></li>
        </c:if>

        <li><a href="admin/productos">Administración de productos</a></li>
    </c:if>

    <c:choose>
        <c:when test="${sessionScope.usuario == null}">
            <li><a href="login">Iniciar sesión</a></li>
            <li><a href="registro">Registrarse</a></li>
        </c:when>
        <c:otherwise>
            <li><a href="logout">Cerrar sesión</a></li>
        </c:otherwise>
    </c:choose>
</ul>