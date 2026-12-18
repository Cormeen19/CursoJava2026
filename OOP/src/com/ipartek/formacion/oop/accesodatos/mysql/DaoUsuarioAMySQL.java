package com.ipartek.formacion.oop.accesodatos.mysql;

import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorCambio;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;
import com.ipartek.formacion.oop.accesodatos.DaoUsuarioA;
import com.ipartek.formacion.oop.pojos.UsuarioA;

public class DaoUsuarioAMySQL extends JdbcDao<UsuarioA> implements DaoUsuarioA{

	public DaoUsuarioAMySQL() {
		super(rs -> new UsuarioA(rs.getLong("id"), rs.getString("email"), rs.getString("password")),
				
				p -> new Object[] {p.getEmail(), p.getPassword(), p.getId()},
				
				"usuarios", new String[] { "email", "password"});
		
	}
}
