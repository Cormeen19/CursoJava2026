package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJ;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public interface DaoUsuario extends DaoJ<Usuario> {
	Optional<Usuario> obtenerPorEmail(String email);
	Iterable<Usuario> obtenerPorIdRol(Long idRol);
}
