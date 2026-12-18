package com.ipartek.formacion.oop.pruebas;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosExceptionJ;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoClienteA;
import com.ipartek.formacion.oop.pojos.ClienteA;

public class DaoClientePruebaA {
	private static final DaoClienteA DAO = Fabrica.fabricar("dao.clienteA");
	public static void main(String[] args) {
		
		
//		dao.obtenerPorNombre("Prueba");
//		dao.obtenerPorPrecio(new BigDecimal("10"), new BigDecimal("100"));
		
//		try {
//			System.out.println(DAO.insertar(new ClienteA(null, " Manuel", "Lopez", "12345678A")));
//		} catch (AccesoDatosExceptionJ e) {
//			System.out.println("No se ha insertado");
//			e.printStackTrace(); //Para visualizar el error
//		}
		try {
			System.out.println(DAO.modificar(new ClienteA(7L, "Modificado", "Modificadooo", "12345678B")));
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha modificado");
		}
		try {
			DAO.borrar(3L);
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha borrado");
		}

		for (ClienteA cliente : DAO.obtenerTodos()) {
			System.out.println(cliente);
		}
		System.out.println(DAO.obtenerPorId(3L));
		
	}
}
