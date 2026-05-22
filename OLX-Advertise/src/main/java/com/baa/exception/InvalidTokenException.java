package com.baa.exception;

public class InvalidTokenException extends RuntimeException{
	public String message;

	public InvalidTokenException(String message) {
		super();
		this.message = message;
	}

	public InvalidTokenException() {
		super();
	}

	@Override
	public String toString() {
		return "InvalidTokenException [message=" + message + "]";
	}
	
}
