package com.spring.set.util;

public class ErrorStructure<Element> {
	private int errorCode;
	private String errorMessage;
	private Element error;

	public int getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public Element getError() {
		return error;
	}

	public void setError(Element error) {
		this.error = error;
	}

	
}
