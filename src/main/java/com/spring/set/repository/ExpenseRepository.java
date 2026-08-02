package com.spring.set.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.set.modle.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Integer> {

	List<Expense> findByCategoryIgnoreCase(String category);
}
