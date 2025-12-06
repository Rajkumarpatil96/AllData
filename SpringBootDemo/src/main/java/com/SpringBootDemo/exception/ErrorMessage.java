package com.SpringBootDemo.exception;

import org.springframework.http.HttpStatus;

public class ErrorMessage {
private HttpStatus status;
private String message;

public ErrorMessage() {
	super();
}
public ErrorMessage(HttpStatus status, String message) {
	super();
	this.status = status;
	this.message = message;
}
private HttpStatus getStatus() {
	return status;
}
private void setStatus(HttpStatus status) {
	this.status = status;
}
private String getMessage() {
	return message;
}
private void setMessage(String message) {
	this.message = message;
}
@Override
public String toString() {
	return "ErrorMessage [status=" + status + ", message=" + message + "]";
}



}
