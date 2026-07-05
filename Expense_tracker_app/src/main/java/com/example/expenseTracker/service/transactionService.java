package com.example.expenseTracker.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.expenseTracker.Model.Transaction;
import com.example.expenseTracker.Model.User;
import com.example.expenseTracker.Repo.UserRepo;
import com.example.expenseTracker.Repo.transactionRepo;

import jakarta.validation.Valid;

@Service
public class transactionService {
	@Autowired
	transactionRepo tr;

	@Autowired
	UserRepo ur;

	public boolean addtrans(@Valid Transaction transaction, Integer sessionUserId) {

		if (sessionUserId != null) {
			User activeuser = ur.findById(sessionUserId).orElse(null);
			if (activeuser != null) {
				transaction.setUser(activeuser);
			}
		}
		Transaction tran = tr.save(transaction);
		return tran != null;

	}

	public List<Transaction> getTransactionsByUserId(Integer userId) {

		return tr.findByUser_Id(userId);
	}

	public double getIncomeSum(Integer userId) {
		return tr.getTotalIncomeByUserId(userId);
	}

	public double getExpenseSum(Integer userId) {
		return tr.getTotalExpenseByUserId(userId);
	}

	public List<Transaction> getUserByDateAndCategory(Integer userid, String category, LocalDate startDate,
			LocalDate endDate) {
		
		List<Transaction>tlist=tr.getAnalyatics(userid,category,startDate,endDate);

		return (tlist != null) ? tlist : new ArrayList<>();
	}

	public List<Transaction> getTransactionByUserId(Integer userid) {
		
		List<Transaction>tlist=tr.getAnalyatics(userid);
		return (tlist != null) ? tlist : new ArrayList<>();
	}

	
}
