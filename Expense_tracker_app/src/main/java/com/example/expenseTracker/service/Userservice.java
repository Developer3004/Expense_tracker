package com.example.expenseTracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.expenseTracker.Model.User;
import com.example.expenseTracker.Repo.UserRepo;

@Service
public class Userservice {
	
	@Autowired
	UserRepo ur;

	public boolean registeruser(User user) {
		User u=ur.save(user);
		if(u!=null)
		{
			return true;
		}
		return false;
	}

	public User verifylogin(String username, String password) {
		User u=ur.findByUsername(username);
		if(u!=null)
		{
			if(password.equals(u.getPassword()))
			{
				return u;
			}
		}
		return null;
	}

	

}
