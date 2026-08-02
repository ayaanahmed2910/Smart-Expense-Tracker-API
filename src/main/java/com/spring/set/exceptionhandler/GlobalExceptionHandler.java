package com.spring.set.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.set.exceptions.ExpenseNotFoundByCategoryException;
import com.spring.set.exceptions.ExpenseNotFoundByIdException;
import com.spring.set.exceptions.ExpenseNotFoundException;
import com.spring.set.util.ErrorStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public ResponseEntity<ErrorStructure<String>> handleExpenseNotFound(ExpenseNotFoundException ex){
		
		ErrorStructure<String> es = new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setErrorMessage(ex.getMessage());
		es.setError("No Expense object available in the database");
		
		return new ResponseEntity<ErrorStructure<String>>(es, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure<String>> hadleExpenceNotFoundByCategory(ExpenseNotFoundByCategoryException ex){
	    
		ErrorStructure<String> es = new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setErrorMessage(ex.getMessage());
		es.setError("No Expense of Category object available in the database");
		
		return new ResponseEntity<ErrorStructure<String>>(es, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure<String>>  handleExpenceNotFoundById(ExpenseNotFoundByIdException ex){
		
		ErrorStructure<String> es= new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setError(ex.getMessage());
		es.setErrorMessage("This Id IS not Found In the Databases");
		 return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	}
}
