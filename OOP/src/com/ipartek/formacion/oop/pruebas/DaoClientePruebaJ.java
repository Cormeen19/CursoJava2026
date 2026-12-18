package com.ipartek.formacion.oop.pruebas;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosExceptionJ;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoCliente;
import com.ipartek.formacion.oop.pojos.Cliente;

public class DaoClientePruebaJ {
	private static final DaoCliente DAO = Fabrica.fabricar("dao.cliente");
	public static void main(String[] args) {
		
		
//		dao.obtenerPorNombre("Prueba");
//		dao.obtenerPorPrecio(new BigDecimal("10"), new BigDecimal("100"));
		
		try {
			System.out.println(DAO.insertar(new Cliente(null, "Javier", "Lete", "12345678Z")));
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha insertado");
		}
		try {
			System.out.println(DAO.modificar(new Cliente(4L, "MODIFICADO", "MODIFICADEZ", "12345678z")));
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha modificado");
		}
		try {
			DAO.borrar(3L);
		} catch (AccesoDatosExceptionJ e) {
			System.out.println("No se ha borrado");
		}

		for (Cliente cliente : DAO.obtenerTodos()) {
			System.out.println(cliente);
		}
		System.out.println(DAO.obtenerPorId(2L));
		
	}
}
