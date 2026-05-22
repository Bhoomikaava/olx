package com.baa.exception;

public class InvalidAdvertiseIdException extends RuntimeException{
	private static final long serialVersionUID=1L;
	public String messsage;
	public InvalidAdvertiseIdException(String messsage) {
		super();
		this.messsage = messsage;
	}
	public InvalidAdvertiseIdException() {
		super();
	}
	@Override
	public String toString() {
		return "InvalidAdvertiseIdException [messsage=" + messsage + "]";
	}
	
}
