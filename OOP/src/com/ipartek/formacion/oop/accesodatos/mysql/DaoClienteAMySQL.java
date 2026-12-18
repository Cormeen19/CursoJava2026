package com.ipartek.formacion.oop.accesodatos.mysql;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.JDBC;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;
import com.ipartek.formacion.oop.accesodatos.DaoClienteA;
import com.ipartek.formacion.oop.pojos.ClienteA;

public class DaoClienteAMySQL implements DaoClienteA {
	private static final String SQL_SELECT = "SELECT id, nombre, apellidos, nif FROM clientes";
	private static final String SQL_SELECT_ID = SQL_SELECT + " WHERE id=?";
	private static final String SQL_INSERT = """
			INSERT INTO clientes
			(nombre, apellidos, nif)
			VALUES
			(?,?,?)
			""";
	private static final String SQL_UPDATE = "UPDATE clientes SET nombre=?,apellidos=?,nif=? WHERE id=? ";
	private static final String SQL_DELETE = "DELETE FROM clientes WHERE id=?";

	static class MapeadorClienteA implements MapeadorSelect<ClienteA> {

		@Override
		public ClienteA mapear(ResultSet rs) throws SQLException {
			return new ClienteA(rs.getLong("id"), rs.getString("nombre"), rs.getString("apellidos"),
					rs.getString("nif"));
		}

	}

	
	public Iterable<ClienteA> obtenerTodos() {
		return JDBC.ejecutarConsulta(SQL_SELECT, new MapeadorClienteA());
	}

	@Override
	public Optional<ClienteA> obtenerPorId(Long id) {
		return JDBC.ejecutarConsultaUno(SQL_SELECT_ID, new MapeadorClienteA(), id);
	}

	@Override
	public ClienteA insertar(ClienteA cliente) {
		cliente.setId(JDBC.ejecutarCambio(SQL_INSERT, cliente.getNombre(), cliente.getApellidos(), cliente.getNif()).get());
		return cliente;
	}

	@Override
	public ClienteA modificar(ClienteA cliente) {
		JDBC.ejecutarCambio(SQL_UPDATE, cliente.getNombre(), cliente.getApellidos(), cliente.getNif(),cliente.getId());
		return cliente;
	}

	@Override
	public void borrar(Long id) {
		JDBC.ejecutarCambio(SQL_DELETE, id);
		
	}

}
