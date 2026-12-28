package com.ipartek.formacion.ipartube.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Canal {
	private Long id;
	private String nombre;
	private String descripcion;
	
	private Usuario usuario;
}
