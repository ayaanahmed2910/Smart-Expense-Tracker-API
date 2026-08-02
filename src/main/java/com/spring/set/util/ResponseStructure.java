package com.spring.set.util;

public class ResponseStructure<Element> {
	private int StatusCode;
	private String message;
	private  Element data;
	
	public int getStatusCode() {
		return StatusCode;
	}
	public void setStatusCode(int statusCode) {
		StatusCode = statusCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Element getData() {
		return data;
	}
	public void setData(Element data) {
		this.data = data;
	}
}
