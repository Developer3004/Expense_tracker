package com.example.expenseTracker.Model;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
@Component
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	String  name;
	String email;
	String username;
	String password;
	double monthlyIncome;
	
	 @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	     List<Transaction> transactions;
	  
}
