package com.ipartek.formacion.bibliotecas.accesodatos;

public class AccesoDatosExceptionJ extends RuntimeException {

	private static final long serialVersionUID = -6856288356112442050L;

	public AccesoDatosExceptionJ() {
		super();
	}

	public AccesoDatosExceptionJ(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public AccesoDatosExceptionJ(String message, Throwable cause) {
		super(message, cause);
	}

	public AccesoDatosExceptionJ(String message) {
		super(message);
	}

	public AccesoDatosExceptionJ(Throwable cause) {
		super(cause);
	}
	
	

}
