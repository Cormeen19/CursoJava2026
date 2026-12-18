package Basicos;

import java.time.LocalDate;
import java.util.Date;

/**
 * Clase de ejemplo de HolaMundo
 */
public class HolaMundo {
	/**
	 * Metodo de inicio de una aplicacion
	 * 
	 * @param args Argumentos recibidos
	 */
	public static void main(String[] args) {
		//Hola mundo
		System.out.println("Hola mundo");
		
		//Comparaciones
		String s1 = new String("Prueba");
		String s2 = new String("Prueba");

		System.out.println(s1);
		System.out.println(s2);

		System.out.println(s1 == s2);// Comparacion de punteros
		System.out.println(s1.equals(s2));// Comparacion de contenido
		
		//Fechas
		Date d = new Date();
		System.out.println(d);
		
		@SuppressWarnings("deprecation")
		Date date2 = new Date(126,10,17);
		System.out.println(date2);
		
		LocalDate ld = LocalDate.now();
		System.out.println(ld);
		
		LocalDate ld2 = LocalDate.of(2026, 11, 17);
		System.out.println(ld2);
		
		LocalDate ld3 = LocalDate.of(2026, 1, 31);
		System.out.println(ld3.plusMonths(1));
	}
}