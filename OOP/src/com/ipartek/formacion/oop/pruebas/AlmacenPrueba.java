package com.ipartek.formacion.oop.pruebas;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ipartek.formacion.oop.pojos.Almacen;
import com.ipartek.formacion.oop.pojos.Persona;
import com.ipartek.formacion.oop.pojos.Producto;

public class AlmacenPrueba {
	public static void main(String[] args) {
		Almacen almacen = new Almacen(null, "Bilbao", new Persona(null, "Javier", "Lete", LocalDate.of(1990, 5, 20)));

		almacen.guardarProducto(new Producto("Portatil", new BigDecimal("1234.56")));
		almacen.guardarProducto(new Producto("Teclado", new BigDecimal("1234.56")));
		almacen.guardarProducto(new Producto("Raton", new BigDecimal("1234.56")));

		System.out.println(almacen);

		for (Producto producto : almacen.getProductos()) {
			System.out.println(producto);
			System.out.println(producto.getPrecioIvaIncluido());
		}

	}
}
