package com.ipartek.formacion.ipartube.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Usuario {
	private Long id;
	private String nombre;
	private String email;
	private String password;
	
	private Rol rol;
}
