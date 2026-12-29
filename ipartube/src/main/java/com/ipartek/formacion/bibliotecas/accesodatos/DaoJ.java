package com.ipartek.formacion.bibliotecas.accesodatos;

import java.util.Optional;

public interface DaoJ<T> {
	default Iterable<T> obtenerTodos(){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}

	default Optional<T> obtenerPorId(Long id){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}


	default T insertar(T objeto){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}


	default T modificar(T objeto){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}


	default void borrar(Long id){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}

}
