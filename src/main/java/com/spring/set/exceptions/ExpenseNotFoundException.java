package com.spring.set.exceptions;

public class ExpenseNotFoundException  extends RuntimeException{
private String message;
    
	public ExpenseNotFoundException(String message) {
		super();
		this.message = message;
	}

	@Override
	public String getMessage() {
		return message;
	}
} 
