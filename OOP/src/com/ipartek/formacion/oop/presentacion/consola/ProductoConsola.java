package com.ipartek.formacion.oop.presentacion.consola;

import static com.ipartek.formacion.bibliotecas.consola.Consola.pfl;
import static com.ipartek.formacion.bibliotecas.consola.Consola.pl;
import static com.ipartek.formacion.bibliotecas.consola.Consola.rBigDecimal;
import static com.ipartek.formacion.bibliotecas.consola.Consola.rInt;
import static com.ipartek.formacion.bibliotecas.consola.Consola.rLong;
import static com.ipartek.formacion.bibliotecas.consola.Consola.rString;

import java.math.BigDecimal;

import com.ipartek.formacion.oop.accesodatos.ProductoDao;

public class ProductoConsola {
	private static final String FORMATO_LISTADO = "%3s\t%-20s\t%10s";
	private static final int SALIR = 0;

	public static void main(String[] args) {
		int opcion;

		do {
			mostrarMenu();

			opcion = rInt("Selecciona una opcion");

			procesarOpcion(opcion);

		} while (opcion != SALIR);
	}

	private static void procesarOpcion(int opcion) {
		switch (opcion) {
		case 1 -> listadoProductos();
		case 2 -> obtenerPorId();
		case 3 -> anyadirProducto();
		case 4 -> modificarProducto();
		case 5 -> eliminarProducto();
		case 0 -> salir();
		default -> pl("Error en la opcion");
		}
	}

	private static void salir() {
		pl("Gracias por usar esta aplicacion");
	}

	private static void eliminarProducto() {
		pl("Eliminar un producto");

		Long id = rLong("Introduce el id del producto que deseas eliminar");

		ProductoDao.eliminarProducto(id);

	}

	private static void modificarProducto() {
		pl("Modificar un producto");

		Long id = rLong("Introduce el id del producto que quieres modificar");

		String nombre = rString("Nombre");
		BigDecimal precio = rBigDecimal("Precio");

		ProductoDao.modificarProducto(id, nombre, precio);

	}

	private static void anyadirProducto() {
		pl("Añadir un producto");

		String nombre = rString("Nombre");
		BigDecimal precio = rBigDecimal("Precio");

		ProductoDao.anyadirProducto(nombre, precio);

	}

	private static void obtenerPorId() {
		pl("Obtener Producto por id");
		Long id = rLong("id");
		pfl(FORMATO_LISTADO, "ID", "Nombre", "Precio");
		pfl(FORMATO_LISTADO, "==", "======", "======");
		ProductoDao.obtenerPorId(id);
	}

	private static void listadoProductos() {
		pl("Listado Productos");

		pfl(FORMATO_LISTADO, "ID", "Nombre", "Precio");
		pfl(FORMATO_LISTADO, "==", "======", "======");

		ProductoDao.obtenerTodos();

	}

	private static void mostrarMenu() {
		pl("""

				MENU
				====
				1.Listado Productos
				2.Obtener Producto por id

				3.Añadir un producto
				4.Modificar un producto
				5.Eliminar un producto

				0.Salir

				""");
	}
}
