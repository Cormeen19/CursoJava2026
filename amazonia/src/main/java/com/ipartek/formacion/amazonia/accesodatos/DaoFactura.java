package com.ipartek.formacion.amazonia.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Factura;
import com.ipartek.formacion.bibliotecas.accesodatos.DaoJ;

public interface DaoFactura extends DaoJ<Factura> {
	Optional<String> ultimoNumeroFacturaDeEsteAnyo();
	Factura crearFactura(Long idCliente);
	Factura insertarLineas(Factura factura);
}
