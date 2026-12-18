package com.ipartek.formacion.bibliotecas.accesodatos;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.JDBC;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;
import java.util.stream.Stream;

public class JdbcDao<T extends Identificable<Long>> implements DaoJ<T> {
	private final MapeadorSelect<T> mapeadorSelect;
	private final MapeadorCambio<T> mapeadorCambio;

	private final String sqlSelect;
	private final String sqlSelectId;
	private final String sqlInsert;
	private final String sqlUpdate;
	private final String sqlDelete;

	public JdbcDao(MapeadorSelect<T> mapeadorSelect, MapeadorCambio<T> mapeadorCambio,  String tabla, String... campos) {
		this.mapeadorCambio = mapeadorCambio;
		this.mapeadorSelect = mapeadorSelect;

		sqlSelect = String.format("SELECT id, %s FROM %s ", String.join(", ", campos) , tabla);

		sqlSelectId = sqlSelect + " WHERE id=?";

		sqlInsert = String.format("""
				INSERT INTO %s
				(%s)
				VALUES
				(%s)
				""", tabla, String.join(", ", campos), String.join(", ", Collections.nCopies(campos.length, "?")));

		sqlUpdate = String.format("""
				UPDATE %s
				SET %s
				WHERE id=?
				""", tabla, String.join(", ", Stream.of(campos).map(campo -> campo + "=?").toList()));

		sqlDelete = String.format("DELETE FROM %s WHERE id=?", tabla);
	}

	public Iterable<T> obtenerTodos() {

		return JDBC.ejecutarConsulta(sqlSelect, mapeadorSelect);
	}

	public Optional<T> obtenerPorId(Long id) {
		return JDBC.ejecutarConsultaUno(sqlSelectId, mapeadorSelect, id);
	}

	public T insertar(T objeto) {
		Object[] camposOriginales = mapeadorCambio.mapear(objeto);
		Object[] campos = Arrays.copyOf(camposOriginales, camposOriginales.length - 1);
		objeto.setId(JDBC.ejecutarCambio(sqlInsert, campos).get());
		return objeto;
	}

	public T modificar(T objeto) {
		JDBC.ejecutarCambio(sqlUpdate, mapeadorCambio.mapear(objeto));

		return objeto;
	}

	public void borrar(Long id) {
		JDBC.ejecutarCambio(sqlDelete, id);
	}
}
