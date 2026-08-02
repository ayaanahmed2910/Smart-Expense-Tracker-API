package com.spring.set.exceptions;

public class ExpenseNotFoundByIdException  extends RuntimeException{
	   
	private String message;

	public ExpenseNotFoundByIdException(String message) {	
		this.message = message;
	}

	@Override
	public String getMessage() {
		return message;
	}

	
	  

}
