package com.syf.offerManagement.model;

public class UserResponse {

	private String statusCode;
	
	private String message;
	
	private Object data;
	
	
	public UserResponse() {
		
	}
	public UserResponse(String statusCode,String message,Object data) {
		this.statusCode = statusCode;
		this.message = message;
		this.data = data;
		
	}
	
	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	@Override
	public String toString() {
		return "UserResponse [statusCode=" + statusCode + ", message=" + message + ", data=" + data + "]";
	}
	
	
	
	

	
}
