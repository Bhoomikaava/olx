package com.baa.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Controller
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	@ExceptionHandler(value= {InvalidAdvertiseIdException.class,InvalidTokenException.class})
	public ResponseEntity<Object> handleInvalid(Exception ex,WebRequest req) throws Exception{
		String bodyofResponse = ex.toString();
		return handleExceptionInternal(ex,bodyofResponse,new HttpHeaders(),HttpStatus.NOT_FOUND,req);
	}
}
