package com.ipartek.formacion.oop.presentacion.consola;

import java.time.LocalDate;

import com.ipartek.formacion.oop.accesodatos.PersonaDao;
import com.ipartek.formacion.oop.pojos.Persona;

import static com.ipartek.formacion.bibliotecas.consola.Consola.*;

public class PersonaConsola {

	private static final String FORMATO_LISTADO = "%-20s %-20s %s";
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
		case 1 -> listado();
		case 2 -> obtenerPorId();
		case 3 -> alta();
		case 4 -> modificacion();
		case 5 -> baja();
		case 0 -> salir();
		default -> pl("Error en la opcion");
		}
	}

	private static void modificacion() {
		pl("Modificacion");
		//Pedimos la id de la persona que queremos modificar
		Long id = rLong("id");
		/*Usamos el metodo obtener id para buscar la persona con la cual 
		 *coincida el id proporcionado por el usuario*/
		Persona persona = PersonaDao.obtenerPorId(id);
		/*En el caso de que la id proporcionada por el usuario coincida con una 
		 *ya guardada en el Treemap de PERSONAS pasamos a pedirle los nuevos datos
		 *para poder realizar la modificacion*/
		if (persona != null) {
			String nombre = rString("Nombre");
			String apellidos = rString("Apellidos");
			LocalDate fechaNacimiento = rLocalDate("Fecha de nacimiento");
			//Creamos una nueva persona con los datos modificados
			Persona personaModificada = new Persona(persona.id(),nombre,apellidos,fechaNacimiento);
			pl(PersonaDao.modificar(personaModificada));
			
		}else {
			/*En el caso de que la id proporcionada por el usuario no coincida 
			 *con la de ninguna de las personas que estan guardadas en el TreeMap de PERSONAS
			 *mostramos un mensaje */
			pl("No existe ninguna persona con ese ID");
		}
		
	}

	private static void alta() {
		pl("Alta");

		String nombre = rString("Nombre");
		String apellidos = rString("Apellidos");
		LocalDate fechaNacimiento = rLocalDate("Fecha de nacimiento");

		Persona persona = new Persona(null, nombre, apellidos, fechaNacimiento);

		pl(PersonaDao.insertar(persona));
	}

	private static void salir() {
		pl("Gracias por usar esta aplicacion");
	}
	
	private static void baja(){
		pl("Baja");
		Long id = rLong("id");
		Persona persona = PersonaDao.obtenerPorId(id);
		if (persona != null) {
			PersonaDao.borrar(id);
		}else {
			pl("No existe ninguna persona con ese id");
		}
	}
	
	private static void obtenerPorId() {
		pl("Obtener por id");
		Long id = rLong("id");
		Persona persona = PersonaDao.obtenerPorId(id);
		pfl(FORMATO_LISTADO,"Nombre","Apellidos","Fecha de nacimiento");
		pfl(FORMATO_LISTADO,"======","=========","===================");
		pfl(FORMATO_LISTADO,persona.nombre(),persona.apellidos(),persona.fechaNacimiento());
	}
	
	private static void listado() {
		pl("Listado");

		pfl(FORMATO_LISTADO,"Nombre","Apellidos","Fecha de nacimiento");
		pfl(FORMATO_LISTADO,"======","=========","===================");
		
		for (Persona persona : PersonaDao.obtenerTodos()) {
			pfl(FORMATO_LISTADO,persona.nombre(),persona.apellidos(),persona.fechaNacimiento());
		}
	}

	private static void mostrarMenu() {
		pl("""
				
				MENU
				====
				1.Listado
				2.Obtener por id

				3.Alta
				4.Modificacion
				5.Baja

				0.Salir

				""");
	}

}
