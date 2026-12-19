package com.ipartek.formacion.amazonia.accesodatos;

import com.ipartek.formacion.amazonia.modelos.Cliente;
import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;

public class DaoClienteMySql extends JdbcDao<Cliente> implements DaoCliente{
	public DaoClienteMySql() {
		super(rs -> new Cliente(rs.getLong("id"),rs.getString("nombre"),rs.getString("apellidos"),rs.getString("nif")),
				p -> new Object[] {p.getNombre(), p.getApellidos(), p.getNif(), p.getId()}, "clientes",
				new String[] {"nombre","apellidos","nif"});
	}
}
