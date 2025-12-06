package com.User.Registration.util;

import java.io.Serializable;

public class ApiResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String message;
	
	private boolean success;
	
	private Object result;
	

	public ApiResponse(String message, boolean success, Object result) {
		super();
		this.message = message;
		this.success = success;
		this.result = result;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public Object getResult() {
		return result;
	}

	public void setResult(Object result) {
		this.result = result;
	}

	@Override
	public String toString() {
		return "ApiResponse [message=" + message + ", success=" + success + ", result=" + result + "]";
	}
	
}
