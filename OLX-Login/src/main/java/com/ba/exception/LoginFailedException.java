package com.ba.exception;

public class LoginFailedException extends RuntimeException{
	String message;

	public LoginFailedException() {
		super();
	}

	public LoginFailedException(String message) {
		super();
		this.message = message;
	}

	@Override
	public String toString() {
		return "LoginFailedException [message=" + message + "]";
	}
	
}
