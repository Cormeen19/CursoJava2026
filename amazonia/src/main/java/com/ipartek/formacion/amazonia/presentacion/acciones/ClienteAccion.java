package com.ipartek.formacion.amazonia.presentacion.acciones;

import com.ipartek.formacion.amazonia.accesodatos.DaoCliente;
import com.ipartek.formacion.amazonia.accesodatos.DaoUsuario;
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
		// Recoger la información de la petición
		String sId = cfp.getParametro("id");
		String nombre = cfp.getParametro("nombre");
		String apellidos = cfp.getParametro("apellidos");
		String nif = cfp.getParametro("nif");
		String email = cfp.getParametro("email");

		// Convertir los datos que lo necesiten
		Long id = sId.isBlank() ? null : Long.parseLong(sId);

		// Crear modelo
		Cliente cliente = new Cliente(id, nombre, apellidos, nif);

		// Ejecutar lógica de negocio
		DaoCliente dao = Fabrica.fabricar("dao.cliente");

		if (id == null) {

			// Insertar cliente
			dao.insertar(cliente);

			// Asociar cliente al usuario
			DaoUsuario daoUsuario = Fabrica.fabricar("dao.usuario");

			daoUsuario.actualizarCliente(cliente.getId(), email);

		} else {
			dao.modificar(cliente);
		}

		return "redirect:/admin/productos";

	}
}
