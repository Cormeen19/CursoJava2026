package com.ipartek.formacion.oop.pruebas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcProductos {
//	public static void main(String[] args) throws SQLException {
//		String url = "jdbc:mysql://localhost:3306/java_2993_basicos";
//		String user = "admin";
//		String pass = "1234";
//		
//		Connection con = DriverManager.getConnection(url,user,pass);
//		Statement st = con.createStatement();
//		
//		
//	}
	
	public static Connection conectar() {
		String url = "jdbc:mysql://localhost:3306/java_2993_basicos";
		String user = "admin";
		String pass = "1234";
		
		Connection con = null; 
		
		try {
			con = DriverManager.getConnection(url,user,pass);
		} catch (SQLException e) {
			System.out.println("La conexion a la base de datos no se ha podido realizar");
		}
		return con; 
	}
}
