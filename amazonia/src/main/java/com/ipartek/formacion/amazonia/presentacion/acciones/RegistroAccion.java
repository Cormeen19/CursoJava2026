package com.ipartek.formacion.amazonia.presentacion.acciones;

import com.ipartek.formacion.bibliotecas.controladores.Ruta;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoUsuario;
import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class RegistroAccion {
	@Ruta("/registro")
	public String login(ControladorFrontalParametros cfp) {
		return "registro";
	}

	@Ruta(value = "/registro", metodo = TipoMetodo.POST)
	public String registroPost(ControladorFrontalParametros cfp) {
		// Recoger la informacion de la peticion
		String email = cfp.getParametro("email");
		String password = cfp.getParametro("password");

		// Crear modelos basados en esos datos
		Usuario registroForm = new Usuario(null, email, password);

		// Ejecutar la logica de negocio
		DaoUsuario dao = Fabrica.fabricar("dao.usuario");

		Optional<Usuario> usuarioExistente = dao.obtenerPorEmail(email);

		if (usuarioExistente.isPresent()) {
			// El email ya esta registrado -> volver al formulario con un aviso
			return "redirect:/registro?error=emailDuplicado";
		}

		// Si no existe lo insertamos
		try {
			Usuario registroUsuario = dao.insertar(registroForm);

			if (registroUsuario != null) {
				return "redirect:/login";
			} else {
				return "redirect:/registro?error=emailDuplicado";
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "redirect:/registro?error=errorGeneral";

		}
	}
}
