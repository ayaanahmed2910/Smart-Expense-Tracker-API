package com.spring.set.service;

import java.util.List;

import com.spring.set.modle.Expense;



public interface ExpenseService {
     
	Expense CreateExpense(Expense expense);

	List<Expense> fetchAllExpenses();

	double getTotalByCategory(String category);

	double getTotalExpenses();

	List<Expense> fetchBycategory(String category);

	Expense removeById(int id);
}
