package com.ipartek.formacion.oop.accesodatos.mysql;

import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.oop.accesodatos.DaoProductoA;
import com.ipartek.formacion.oop.pojos.ProductoA;

public class DaoProductoAMySQL extends JdbcDao<ProductoA> implements DaoProductoA {

	public DaoProductoAMySQL() {
		super(rs -> new ProductoA(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio")),
				
				p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() }, 
				
				"productos", new String[] { "nombre", "precio" });

	}

}
