<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<form action="registro" method="post">
	<input name="email" placeholder="Email"> <input name="password"
		placeholder="Contraseña">
		
	<button>Registrarse</button>
	
	<c:if test="${param.error == 'emailDuplicado'}">
		<p style="color: red; font-weight: bold;">El correo que intentas
			registrar ya existe.</p>
	</c:if>

	<c:if test="${param.error == 'errorGeneral'}">
		<p style="color: red; font-weight: bold;">Ha ocurrido un error.
			Inténtalo de nuevo.</p>
	</c:if>

</form>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>