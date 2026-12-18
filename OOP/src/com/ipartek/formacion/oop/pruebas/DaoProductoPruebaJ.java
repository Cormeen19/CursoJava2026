package com.ipartek.formacion.oop.pruebas;

import java.math.BigDecimal;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosExceptionJ;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoProductoJ;
import com.ipartek.formacion.oop.pojos.Producto;

public class DaoProductoPruebaJ {
	public static void main(String[] args) {
		DaoProductoJ dao = Fabrica.fabricar("dao.producto");
		
//		dao.obtenerPorNombre("Prueba");
//		dao.obtenerPorPrecio(new BigDecimal("10"), new BigDecimal("100"));
		
		try {
			System.out.println(dao.insertar(new Producto("Botella230", new BigDecimal("3.45"))));
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha insertado");
		}
		System.out.println(dao.modificar(new Producto(13L, "balooooooooooooo8888n", BigDecimal.ONE)));
		try {
			dao.borrar(22L);
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha borrado");
		}

		for (Producto producto : dao.obtenerTodos()) {
			System.out.println(producto);
		}
		System.out.println(dao.obtenerPorId(20L).get().getNombre());
		
	}
}
