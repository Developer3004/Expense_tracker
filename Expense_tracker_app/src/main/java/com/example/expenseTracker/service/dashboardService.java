package com.example.expenseTracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.expenseTracker.Model.User;
import com.example.expenseTracker.Repo.dashboardRepo;

@Service
public class dashboardService {

	@Autowired
	dashboardRepo dr;
	
	
	public User getUserById(Integer userid) {
		
		return dr.findById(userid).orElse(null);
	}

}
