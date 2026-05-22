package com.ba.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	@ExceptionHandler(value= {LoginFailedException.class})
	public ResponseEntity<Object> handleLoginFailed(Exception ex,WebRequest req) throws Exception{
		String bodyofResponse = ex.toString();
		return handleExceptionInternal(ex,bodyofResponse,new HttpHeaders(),HttpStatus.NOT_FOUND,req);
	}
}
