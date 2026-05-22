package com.zensar.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice  //must
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	//with this ill only get the status message which is there in InvalidStockIdException class no other big log
	@ExceptionHandler(value= {InvalidStockIdException.class})
	public ResponseEntity<Object> handleInvalidStockId(Exception e, WebRequest request) throws Exception{
		System.out.println("GlobalException Handler");
		String clientMessage=e.toString();
		String jsonMessage="{\"error\":\""+clientMessage+"\"}";
		return new ResponseEntity<Object>(jsonMessage,HttpStatus.BAD_REQUEST);
		
	}

}
