package com.maxwell.helloworld.exceptions;

public class InvalidParamsException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public InvalidParamsException(String msg) {
		super(msg);
	}
}
