package com.spring.set.modle;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "expenses")
@Setter
@Getter
public class Expense {

	 @Id
	 @Column(name = "expense_id")
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int id;
	 
	 @Column(name = "expense_title" , nullable = false)
	 private String title;
	 
	 @Column(name = "expense_amount" , nullable = false)
	 private double amount;
	 
	 @Column(name = "expense_category" , nullable = false)
	 private String category;
	 
	 @Column(name = "expense_date" , nullable = false)
	 private LocalDate date;
}
