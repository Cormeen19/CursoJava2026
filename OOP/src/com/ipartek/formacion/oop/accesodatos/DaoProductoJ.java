package com.ipartek.formacion.oop.accesodatos;

import java.math.BigDecimal;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosExceptionJ;
import com.ipartek.formacion.bibliotecas.accesodatos.DaoJ;
import com.ipartek.formacion.oop.pojos.Producto;

public interface DaoProductoJ extends DaoJ<Producto> {
	default Iterable<Producto> obtenerPorNombre(String texto){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}

	default Iterable<Producto> obtenerPorPrecio(BigDecimal minimo, BigDecimal maximo){
		throw new AccesoDatosExceptionJ("NO IMPLEMENTADO");
	}

}
