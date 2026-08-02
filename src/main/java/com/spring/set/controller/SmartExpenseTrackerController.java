package com.spring.set.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.set.modle.Expense;
import com.spring.set.service.ExpenseService;
import com.spring.set.util.ResponseStructure;

import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
public class SmartExpenseTrackerController {
      
	private ExpenseService service;
	
	@PostMapping("/expenses")
	public  ResponseEntity<ResponseStructure<Expense>> addExpenses(@RequestBody Expense  expense){
		Expense savedexpense= service.CreateExpense(expense);
		
		ResponseStructure<Expense> rs= new ResponseStructure<Expense>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Expense Object Created Succefully");
		rs.setData(savedexpense);
		
		return new ResponseEntity<ResponseStructure<Expense>>(rs,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/expenses")
	public ResponseEntity<ResponseStructure<List<Expense>>> DisplayAllExpenses(){
		List<Expense> displayExpenses= service.fetchAllExpenses();
		
		ResponseStructure<List<Expense>> rs= new ResponseStructure<List<Expense>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Expense Data Found Successfully");
		rs.setData(displayExpenses);
		
		return new ResponseEntity<ResponseStructure<List<Expense>>>(rs,HttpStatus.FOUND);
	}
	
	@GetMapping("/expenses/total/{category}")
	public ResponseEntity<ResponseStructure<Double>> getTotalExpenseByCategory(@PathVariable String category){
       
		double total = service.getTotalByCategory(category);
		
		ResponseStructure<Double> rs= new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage(" Get Total Expense Data Found Successfully");
		rs.setData(total);
		
		return new ResponseEntity<ResponseStructure<Double>>(rs,HttpStatus.OK) ; 
	}
	
	@GetMapping("/expenses/total")
	public ResponseEntity<ResponseStructure<Double>> getTotalExpense(){
		
		double total = service.getTotalExpenses();
		
		ResponseStructure<Double> rs= new ResponseStructure<Double>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("total Expense Calculated Successfully");
		rs.setData(total);
		
		return new ResponseEntity<ResponseStructure<Double>>(rs,HttpStatus.OK);
		
	}
	
	@GetMapping("/expenses/category/{category}")
	public ResponseEntity<ResponseStructure<List<Expense>>> getExpensesByCategory (@PathVariable String category){

		List<Expense> displayByCategory = service.fetchBycategory(category);
		
		ResponseStructure<List<Expense>> rs = new ResponseStructure<List<Expense>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Data Found By category Succssfully");
		rs.setData(displayByCategory);
		
		return new ResponseEntity<ResponseStructure<List<Expense>>>(rs,HttpStatus.FOUND);	
	}
	
	@DeleteMapping("/expenses/id/{id}")
	public ResponseEntity<ResponseStructure<Expense>> deleteById(@PathVariable int  id){
		Expense deletedExpense= service.removeById(id);
		
		ResponseStructure<Expense> rs = new ResponseStructure<Expense>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Data Deleted Succssfully");
		rs.setData(deletedExpense);
		
		return new ResponseEntity<ResponseStructure<Expense>>(rs,HttpStatus.OK);
	}
}
