package com.spring.set.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.spring.set.exceptions.ExpenseNotFoundByCategoryException;
import com.spring.set.exceptions.ExpenseNotFoundByIdException;
import com.spring.set.exceptions.ExpenseNotFoundException;
import com.spring.set.modle.Expense;
import com.spring.set.repository.ExpenseRepository;
import com.spring.set.service.ExpenseService;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class ExpenseServiceImpl  implements ExpenseService{
      
	private ExpenseRepository repository;

	@Override
	public Expense CreateExpense(Expense expense) {
		return repository.save(expense);
	}

	@Override
	public List<Expense> fetchAllExpenses() {
			List<Expense> expenses =repository.findAll();
			if(expenses.isEmpty()) {
			  throw new ExpenseNotFoundException("No Expense Found ");
			}else {
				return expenses;
			}
		
	}

	@Override
	public double getTotalByCategory(String category) {
			 double total=0;
			 List<Expense> expenses= repository.findAll();
			 for(Expense exp:expenses) {
				 if(exp.getCategory().equalsIgnoreCase(category)) {
					 total=total+exp.getAmount();
				 }
			 }
		return total;
	}

	@Override
	public double getTotalExpenses() {
			double total=0;
			List<Expense> expenses=repository.findAll();
			for(Expense exp:expenses) {
				total = total+exp.getAmount();
			}
		return total;
	}

	@Override
	public List<Expense> fetchBycategory(String category) {
		List<Expense> expenses =repository.findByCategoryIgnoreCase(category);
		if(expenses.isEmpty()) {
		  throw new ExpenseNotFoundByCategoryException("No Expense Found By Category");
		}else {
			return expenses;
		}
		
	}

	@Override
	public Expense removeById(int id) {
         Optional<Expense> optional = repository.findById(id);
         if(optional.isEmpty()) {
        	  throw  new  ExpenseNotFoundByIdException("the Expense_Id NOT Found");
         }else{
        	 Expense exstingExpense = optional.get();
        	 repository.delete(exstingExpense);
        	 
        	 return exstingExpense;
         }
		
	}
}
