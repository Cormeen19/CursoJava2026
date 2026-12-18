package com.ipartek.formacion.oop.pruebas;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosExceptionJ;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoUsuarioA;
import com.ipartek.formacion.oop.pojos.UsuarioA;

public class DaoUsuarioAPrueba {
	public static void main(String[] args) {
		DaoUsuarioA dao = Fabrica.fabricar("dao.usuarioA");

//		dao.obtenerPorNombre("Prueba");
//		dao.obtenerPorPrecio(new BigDecimal("10"), new BigDecimal("100"));

		try {
			System.out.println(dao.insertar(new UsuarioA(null,"iker@email.net", "iker")));
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha insertado");
		}
//		System.out.println(dao.modificar(new ProductoA(5L, "baloooooooooon", BigDecimal.ONE)));
//		try {
//			dao.borrar(5L);
//		} catch (AccesoDatosExceptionJ e) {
//			System.out.println("No se ha borrado");
//		}

//		for (ProductoA producto : dao.obtenerTodos()) {
//			System.out.println(producto);
//		}
//		System.out.println(dao.obtenerPorId(6L).get().getNombre());

	}
}
