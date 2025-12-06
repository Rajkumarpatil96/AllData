package com.SpringBootDemo.exception;

import java.net.http.HttpHeaders;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@ControllerAdvice
public class RestResponseEntityException extends ResponseEntityExceptionHandler{
	@ExceptionHandler(EmployeeNotFoundException.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorMessage EmployeeNotFoundHandler(EmployeeNotFoundException ex ) {
		
		ErrorMessage message= new ErrorMessage(HttpStatus.NOT_FOUND, ex.getMessage());
		return message;
		
	}
	
	@ExceptionHandler(Exception.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ErrorMessage EmployeeNotFoundHandler(Exception ex) {
		ErrorMessage message= new ErrorMessage(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
		return message;
		
	}
	



}
