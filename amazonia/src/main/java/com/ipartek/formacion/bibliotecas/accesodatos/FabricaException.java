package com.ipartek.formacion.bibliotecas.accesodatos;

public class FabricaException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5774454653385836109L;

	public FabricaException() {
		super();
	}

	public FabricaException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public FabricaException(String message, Throwable cause) {
		super(message, cause);
	}

	public FabricaException(String message) {
		super(message);
	}

	public FabricaException(Throwable cause) {
		super(cause);
	}
	
}
