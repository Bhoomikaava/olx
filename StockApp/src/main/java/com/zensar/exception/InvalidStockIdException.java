package com.zensar.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND) //404 and big log
//to avoid 500 status or error ie internal server error and it gives a very big log, so we use @ResponseStatus
public class InvalidStockIdException extends RuntimeException{
	private String message;

	public InvalidStockIdException(String message) {
		super();
		this.message = message;
	}

	public InvalidStockIdException() {
		super();
	}

	@Override
	public String toString() {
		return "Invalid Stock Id Exception=" + message ;
	}
	
}
