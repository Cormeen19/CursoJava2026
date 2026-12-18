package com.ipartek.formacion.oop.pruebas;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosExceptionJ;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoProductoA;
import com.ipartek.formacion.oop.pojos.ProductoA;

public class DaoProductoAPrueba {
	public static void main(String[] args) {
		DaoProductoA dao = Fabrica.fabricar("dao.productoA");

//		dao.obtenerPorNombre("Prueba");
//		dao.obtenerPorPrecio(new BigDecimal("10"), new BigDecimal("100"));

//		try {
//			System.out.println(dao.insertar(new ProductoA("Botella", new BigDecimal("3.45"))));
//		} catch (AccesoDatosExceptionJ e) {
//			System.out.println("No se ha insertado");
//		}
//		System.out.println(dao.modificar(new ProductoA(5L, "baloooooooooon", BigDecimal.ONE)));
//		try {
//			dao.borrar(5L);
//		} catch (AccesoDatosExceptionJ e) {
//			System.out.println("No se ha borrado");
//		}

//		for (ProductoA producto : dao.obtenerTodos()) {
//			System.out.println(producto);
//		}
		System.out.println(dao.obtenerPorId(6L).get().getNombre());

	}
}
