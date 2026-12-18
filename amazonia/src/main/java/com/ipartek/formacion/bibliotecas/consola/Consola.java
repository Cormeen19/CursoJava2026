package com.ipartek.formacion.bibliotecas.consola;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Consola {
	public static String FORMATO_FECHA = "dd/MM/yyyy";
	static Scanner sc = new Scanner(System.in);

	private static DateTimeFormatter getFormateadorFecha() {
		return DateTimeFormatter.ofPattern(FORMATO_FECHA);
	}

	public static void pfl(String formato, Object... args) {
		System.out.printf(formato + "\n", args);
	}

	public static void pl(Object mensaje) {
		System.out.println(mensaje);
	}

	public static void p(Object mensaje) {
		System.out.println(mensaje);
	}

	public static Long rLong(String mensaje) {
		p(mensaje + ": ");
		Long numero = sc.nextLong();
		sc.nextLine();
		return numero;
	}
	
	public static BigDecimal rBigDecimal(String mensaje) {
		p(mensaje+": ");
		BigDecimal numero = sc.nextBigDecimal();
		sc.nextLine();
		return numero;
	}
	
	public static String rString(String mensaje) {
		p(mensaje + ": ");
		return sc.nextLine();
	}

	public static int rInt(String mensaje) {
		Integer entero = null;

		boolean repetir = true;

		do {
			String texto = rString(mensaje);
			try {
				entero = Integer.parseInt(texto);

				repetir = false;

			} catch (NumberFormatException e) {
				pl("Error en el formato del numero");
			}
		} while (repetir);
		return entero;
	}

	public static LocalDate rLocalDate(String mensaje) {
		LocalDate localDate = null;

		boolean repetir = true;
		do {
			String texto = rString(String.format("%s (%s)", mensaje, FORMATO_FECHA));
			try {
				localDate = LocalDate.parse(texto, getFormateadorFecha());

				repetir = false;
			} catch (DateTimeParseException e) {
				pl("Error en la fecha");
			}
		} while (repetir);

		return localDate;
	}

}
