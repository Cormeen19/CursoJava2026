package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Video;

public class DaoVideoJpa implements DaoVideo{

	@Override
	public Iterable<Video> obtenerTodos() {
		return DaoJpa.ejecutarJpa(em -> em.createQuery("from Video", Video.class).getResultList());
	}

	@Override
	public Optional<Video> obtenerPorId(Long id) {
		return DaoJpa.ejecutarJpa(em -> {
			var video = Optional.ofNullable(em.find(Video.class, id));
			
			video.ifPresent(r -> r.getCanal());
			
			return video;
		});
	}

	@Override
	public Video insertar(Video video) {
		return DaoJpa.ejecutarJpa(em -> {
			em.persist(video);
			return video;
		});
	}

	@Override
	public Video modificar(Video video) {
		return DaoJpa.ejecutarJpa(em -> {
			em.merge(video);
			return video;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJpa.ejecutarJpa(em -> {
			em.remove(em.find(Video.class, id));
			return null;
		});
	}
	
}
