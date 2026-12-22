package com.ipartek.formacion.amazonia.accesodatos;

import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.bibliotecas.accesodatos.JdbcSpDao;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorCambio;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;

public class DaoProductoMySql extends JdbcSpDao<Producto> implements DaoProducto {

	public DaoProductoMySql() {
		super(rs -> new Producto(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio")),
				p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() }, "productos", 
				"nombre","precio");
	}

}
