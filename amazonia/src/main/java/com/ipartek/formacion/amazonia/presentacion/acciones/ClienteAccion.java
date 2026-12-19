package com.ipartek.formacion.amazonia.presentacion.acciones;

import com.ipartek.formacion.amazonia.accesodatos.DaoCliente;
import com.ipartek.formacion.amazonia.modelos.Cliente;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class ClienteAccion {
	@Ruta("/cliente")
	public String login(ControladorFrontalParametros cfp) {
		return "cliente";
	}
	
	@Ruta(value = "/cliente", metodo = TipoMetodo.POST)
	public String datosClientePost(ControladorFrontalParametros cfp) {
		//Recoger la informacion de la peticion
		String sId = cfp.getParametro("id");
		String nombre = cfp.getParametro("nombre");
		String apellidos = cfp.getParametro("apellidos");
		String nif = cfp.getParametro("nif");
		
		//Convertir los datos que lo necesiten
		Long id = sId.isBlank() ? null : Long.parseLong(sId);
		
		//Crear modelos basados en esos datos 
		Cliente cliente = new Cliente(id,nombre,apellidos,nif);
		
		//Ejecutar la logica de negocio
		DaoCliente dao = Fabrica.fabricar("dao.cliente");
		
		if (id == null) {
			dao.insertar(cliente);
		} else {
			dao.modificar(cliente);
		}
		
		return "redirect:/admin/productos";

	}
}
