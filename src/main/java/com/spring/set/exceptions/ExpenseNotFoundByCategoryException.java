package com.spring.set.exceptions;

public class ExpenseNotFoundByCategoryException extends RuntimeException {

	private String message;

	public ExpenseNotFoundByCategoryException(String message) {

		this.message = message;
	}

	@Override
	public String getMessage() {
		return message;
	}

}
