package com.ipartek.formacion.oop.accesodatos;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.ipartek.formacion.oop.pruebas.JdbcProductos;
import com.ipartek.formacion.oop.pojos.Producto;

public class ProductoDao {
	private static final ArrayList<Producto> listaProductos = new ArrayList();

	public static void obtenerTodos() {
		String sql = "SELECT * FROM productos";

		try (Connection con = JdbcProductos.conectar();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				System.out.printf("%3s\t%-20s\t%10s\n", rs.getLong("id"), rs.getString("nombre"),
						rs.getBigDecimal("precio"));
			}
		} catch (SQLException e) {
			System.out.println("No se ha podido realizar la consulta solicitada");
		}
		
	}

	public static void obtenerPorId(Long id) {
		String sql = "SELECT * FROM productos WHERE id=" + id;

		try (Connection con = JdbcProductos.conectar();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			if (rs.next()) {
				System.out.printf("%3s\t%-20s\t%10s\n", rs.getLong("id"), rs.getString("nombre"),
						rs.getBigDecimal("precio"));
			}
		} catch (SQLException e) {
			System.out.println("No se ha podido realizar la consulta solicitada");
		}
		
	}

	public static void anyadirProducto(String nombre, BigDecimal precio) {
		String sql = "INSERT INTO productos (nombre, precio) VALUES ('" + nombre + "'," + precio + ")";
		try (Connection con = JdbcProductos.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

			int filas = ps.executeUpdate();

			if (filas > 0) {
				System.out.println("Producto insertado correctamente");
			}

		} catch (SQLException e) {
			System.out.println("No se ha podido insertar el producto correctamente");
			e.printStackTrace();
		}

	}

	public static void eliminarProducto(Long id) {
		String sql = "DELETE FROM productos WHERE id=" + id;

		try (Connection con = JdbcProductos.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

			// ps.setLong(1, id);

			int filas = ps.executeUpdate();

			if (filas > 0) {
				System.out.println("Producto eliminado correctamente");
			} else {
				System.out.println("No existe ningun producto con ese ID");
			}

		} catch (SQLException e) {
			System.out.println("No se ha podido eliminar el producto");
			e.printStackTrace();
		}
	}

	public static void modificarProducto(Long id, String nombre, BigDecimal precio) {
		String sql = "UPDATE productos SET nombre='" + nombre + "', precio= " + precio + "WHERE id=" + id;

		try (Connection con = JdbcProductos.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

			// ps.setLong(1, id);

			int filas = ps.executeUpdate();

			if (filas > 0) {
				System.out.println("Producto actualizado correctamente");
			} else {
				System.out.println("No existe ningun producto con ese ID");
			}

		} catch (SQLException e) {
			System.out.println("No se ha podido eliminar el producto");
			e.printStackTrace();
		}

	}

}
