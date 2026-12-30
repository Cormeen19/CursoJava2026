package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Rol;

public class DaoCanalJpa implements DaoCanal{

	@Override
	public Iterable<Canal> obtenerTodos() {
		return DaoJpa.ejecutarJpa(em -> em.createQuery("from Canal", Canal.class).getResultList());
	}

	@Override
	public Optional<Canal> obtenerPorId(Long id) {
		return DaoJpa.ejecutarJpa(em -> {
			var canal = Optional.ofNullable(em.find(Canal.class, id));
			
			canal.ifPresent(r -> r.getUsuario());
			
			return canal;
		});
	}

	@Override
	public Canal insertar(Canal canal) {
		return DaoJpa.ejecutarJpa(em -> {
			em.persist(canal);
			return canal;
		});
	}

	@Override
	public Canal modificar(Canal canal) {
		return DaoJpa.ejecutarJpa(em -> {
			em.merge(canal);
			return canal;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJpa.ejecutarJpa(em -> {
			em.remove(em.find(Canal.class, id));
			return null;
		});
	}

}
