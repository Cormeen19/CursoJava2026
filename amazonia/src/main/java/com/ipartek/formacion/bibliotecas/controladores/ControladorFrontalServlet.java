package com.ipartek.formacion.bibliotecas.controladores;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;

import io.github.classgraph.AnnotationEnumValue;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfo;
import io.github.classgraph.MethodInfo;
import io.github.classgraph.ScanResult;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class ControladorFrontalServlet
 */
@WebServlet("/cf/*")
public class ControladorFrontalServlet extends HttpServlet {
	public static final String COMANDO = "@comando";

	private static final long serialVersionUID = -218929995325906349L;

	private Map<String, Method> rutados = new HashMap<>();

	public ControladorFrontalServlet() {
		try (ScanResult scan = new ClassGraph().enableClasspath().enableClassInfo().enableMethodInfo()
				.enableAnnotationInfo().scan()) {
			for (ClassInfo infoClase : scan.getClassesWithMethodAnnotation(Ruta.class.getName())) {
				System.out.println("Clase: " + infoClase.getName());

				for (MethodInfo infoMetodo : infoClase.getMethodInfoWithAnnotation(Ruta.class.getName())) {

					System.out.println("Metodo: " + infoMetodo.getName());

					String ruta = infoMetodo.getDirectAnnotationInfo(Ruta.class).getParameterValues().get("value")
							.getValue().toString();

					AnnotationEnumValue metodoHttp = (AnnotationEnumValue) infoMetodo
							.getDirectAnnotationInfo(Ruta.class).getParameterValues().get("metodo").getValue();

					System.out.println("Ruta: " + ruta);

					Class<?> clase = Class.forName(infoClase.getName());

					try {
						Method metodo = clase.getMethod(infoMetodo.getName(), ControladorFrontalParametros.class);

						rutados.put(metodoHttp.getValueName() + ruta, metodo);
					} catch (NoSuchMethodException e) {
						throw new ControladorFrontalException(
								String.format("Error al buscar el metodo %s", infoMetodo.getName()));
					}
				}
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		for (Entry<String, Method> par : rutados.entrySet()) {
			System.out.printf("%s\t%s\n", par.getKey(), par.getValue());
		}
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la informacion de la peticion
		String metodoHttp = request.getMethod();
		HttpSession session = request.getSession();
		Enumeration<String> claves = session.getAttributeNames();

		String pathInfo = request.getPathInfo() == null ? "/" : request.getPathInfo();

//		if("/logout".equals(pathInfo)) {
//			session.invalidate();
//			response.sendRedirect(request.getContextPath()+ "/cf/");
//			return;
//		}

		// Convertir los datos que lo necesiten
		Map<String, Object> sesion = new HashMap<>();

		while (claves.hasMoreElements()) {
			String clave = claves.nextElement();
			sesion.put(clave, session.getAttribute(clave));

		}

		Map<String, String[]> parametros = request.getParameterMap();

		Map<String, Object> modeloVista = new HashMap<>();
		Map<String, Object> sesionSalida = new HashMap<>();

		// Crear modelos basados en esos datos
		ControladorFrontalParametros cfp = new ControladorFrontalParametros(parametros, sesion, modeloVista,
				sesionSalida);

		// Ejecutar la logica de negocio
		Method metodo = rutados.get(metodoHttp + pathInfo);

		if (metodo == null) {
			throw new ControladorFrontalException("No esta mapeada la ruta " + pathInfo);
		}

		String rutaJsp;
		try {
			Class<?> clase = metodo.getDeclaringClass();
			Constructor<?> constructor = clase.getDeclaredConstructor();
			Object objeto = constructor.newInstance();

			rutaJsp = (String) metodo.invoke(objeto, cfp);
		} catch (Exception e) {
			throw new ControladorFrontalException("Ha habido un problema al buscar la accion " + pathInfo
					+ " dando como resultado el metodo " + metodo, e);
		}

		if (sesionSalida.containsKey(COMANDO)) {
			switch (sesionSalida.get(COMANDO).toString()) {
			case "logout" -> session.invalidate();
			default -> throw new ControladorFrontalException("No se reconoce el comando");
			}
			sesionSalida.remove(COMANDO);
		}

		// Crear modelo para la siguiente vista
		for (Entry<String, Object> par : modeloVista.entrySet()) {
			request.setAttribute(par.getKey(), par.getValue());
		}

		for (Entry<String, Object> par : sesionSalida.entrySet()) {
			session.setAttribute(par.getKey(), par.getValue());
		}

		if (rutaJsp.startsWith("redirect:")) {
			response.sendRedirect(request.getContextPath() + "/cf" + rutaJsp.replace("redirect:", ""));
		} else {
			// Mostrar la siguiente vista
			request.getRequestDispatcher("/WEB-INF/vistas/" + rutaJsp + ".jsp").forward(request, response);
		}

	}
}
