package com.spring.ExceptionHandler;

public class exceptionhandler extends RuntimeException {

	private String message;

	public exceptionhandler(String message) {

		this.message = message;
	}

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return this.getMessage();
	}

}
