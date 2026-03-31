package com.ecom.orders.exception;

public class BusinessException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final String errorcode;

	public BusinessException(String errorcode, String message) {
		super(message);
		this.errorcode = errorcode;
	}

	public String getErrorcode() {
		return errorcode;
	}

}
