package com.example.expenseTracker.Model;

import java.time.LocalDate;

import org.springframework.stereotype.Component;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
@Component
public class Transaction {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int transactionid;
	@NotBlank(message="Title is required")
	String title;
	@Positive(message="Amount should be positive")
	double amount;
	@NotBlank(message="Catgeory(Food,salary,shopping etc) is required")
	String category;
	@NotBlank(message="tye(Income/Expense) is required")
	String type;
	@NotNull(message="Data is required")
	LocalDate date;
	String Description;
	
	@ManyToOne
	@JoinColumn(name="id")
	User user;
	
	

}
