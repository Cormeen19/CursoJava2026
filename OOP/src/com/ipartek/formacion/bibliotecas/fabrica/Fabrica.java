package com.ipartek.formacion.bibliotecas.fabrica;

import java.util.Properties;

import com.ipartek.formacion.bibliotecas.accesodatos.FabricaException;

public class Fabrica {
	public static <T> T fabricar(String identificador) {
		try {
			// Creamos un objeto de tipo Properties para gestionar las propiedades.
			Properties props = new Properties();
			// Cargamos el fichero de properties que es de donde vamos a sacar el tipo ya
			// predefinido
			props.load(Fabrica.class.getClassLoader().getResourceAsStream("oop.properties"));
			// Creamos una variable mediante la que obtenemos el nombre de la clase
			String nombreClase = props.getProperty(identificador);
			// Obtenemos la clase a partir de su nombre
			Class<T> clase = (Class<T>) Class.forName(nombreClase);
			// Creamos una instancia de esa clase pero sin usar parametros en su contructor
			Object objeto = clase.getDeclaredConstructor().newInstance();
			// Devolvemos el objeto creado
			return (T) objeto;
		} catch (Exception e) {
			throw new FabricaException("Error al cargar el fichero de configuracion", e);

		}

	}
}
