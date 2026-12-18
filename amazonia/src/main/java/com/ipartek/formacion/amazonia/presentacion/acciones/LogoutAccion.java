package com.ipartek.formacion.amazonia.presentacion.acciones;

import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalServlet;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;

public class LogoutAccion {
	@Ruta("/logout")
	public String logout(ControladorFrontalParametros cfp) {
		cfp.sesionSalida().put(ControladorFrontalServlet.COMANDO,"logout");
		return "login";
	}

	
}
