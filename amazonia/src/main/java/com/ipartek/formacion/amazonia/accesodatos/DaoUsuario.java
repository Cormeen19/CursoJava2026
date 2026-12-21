package com.ipartek.formacion.amazonia.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.accesodatos.DaoJ;

public interface DaoUsuario extends DaoJ<Usuario> {
	Optional<Usuario> obtenerPorEmail(String email);
	void actualizarCliente(Long idCliente, String email);
	
}
