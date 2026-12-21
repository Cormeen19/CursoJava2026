package com.ipartek.formacion.amazonia.accesodatos;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.JDBC;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Cliente;
import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.accesodatos.Configuracion;
import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorCambio;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;

public class DaoUsuarioMySql extends JdbcDao<Usuario> implements DaoUsuario {

	private static final String SQL_SELECT_EMAIL = """
			SELECT
		    u.id AS u_id,
		    u.email AS u_email,
		    u.password AS u_password,
		    c.id AS c_id,
		    c.nombre AS c_nombre,
		    c.apellidos AS c_apellidos,
		    c.nif AS c_nif
		FROM
		    usuarios u
		        LEFT JOIN
		    clientes c ON c.id = u.clientes_id
		WHERE
		    email = ?
		""";
	
	private static final  MapeadorSelect<Usuario> MAPEADOR_SELECT_CON_CLIENTE = rs -> {
		// @formatter:off
		
		Cliente cliente = null;
		
		if(rs.getObject("c_id") != null) {
			cliente = new Cliente(
					rs.getLong("c_id"),
					rs.getString("c_nombre"),
					rs.getString("c_apellidos"),
					rs.getString("c_nif")
					);
		}
		
		return new Usuario(
				rs.getLong("u_id"),
				rs.getString("u_email"),
				rs.getString("u_password"),
				Optional.ofNullable(cliente)
				);
		// @formatter:on
	};

	private static final MapeadorSelect<Usuario> MAPEADOR_SELECT = rs -> new Usuario(rs.getLong("id"),
			rs.getString("email"), rs.getString("password"));

	private static final MapeadorCambio<Usuario> MAPEADOR_CAMBIO = p -> new Object[] { p.getEmail(), p.getPassword(),
			p.getId() };

	public DaoUsuarioMySql() {
		super(MAPEADOR_SELECT, MAPEADOR_CAMBIO,

				"usuarios",

				new String[] { "email", "password" });
	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return Configuracion.JDBC.ejecutarConsultaUno(SQL_SELECT_EMAIL,
				MAPEADOR_SELECT_CON_CLIENTE, email);
	}

	@Override
	public Usuario insertar(Usuario usuario) {
		Optional<Long> id = JDBC.ejecutarCambio("INSERT INTO usuarios (email, password) VALUES (?,?)", usuario.getEmail(),usuario.getPassword());
		
		usuario.setId(id.get());
		return usuario;
	}

	@Override
	public void actualizarCliente(Long idCliente, String email) {
		String sql = "UPDATE usuarios SET clientes_id = ? WHERE email = ?";

	    JDBC.ejecutarCambio(sql, idCliente, email);
		
	}

	

}
