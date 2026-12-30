package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Video;

public class DaoVideoJpa  extends DaoJpa<Video> implements DaoVideo{

	public DaoVideoJpa() {
		super(Video.class);
		// TODO Auto-generated constructor stub
	}

	
	
}
