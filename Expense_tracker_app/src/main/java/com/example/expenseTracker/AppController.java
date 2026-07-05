package com.example.expenseTracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.expenseTracker.Model.User;
import com.example.expenseTracker.service.Userservice;

import jakarta.servlet.http.HttpSession;

@Controller
public class AppController {
	
	@Autowired
	Userservice us;
	
	@GetMapping("/login")
	public String getLoginPage()
	{
		return "login";
	}
	
	@PostMapping("/getlogin")
	public String getloginuser(String username ,String password,
			Model model,HttpSession session)
	{
		User islogin=us.verifylogin(username,password);
		if(islogin!=null)
		{
			session.setAttribute("loggesId", islogin.getId());
			// CORRECT
			return "redirect:/home";
		}
		model.addAttribute("msg","Invalid credentials");
		return "login";
		
	}
	
	
	
	@GetMapping("/register")
	public String getregisterpage()
	{
		return "register";
	}
	
	@PostMapping("/getregister")
	public String Getregsiterpage(@ModelAttribute User user)
	{
		boolean isregister=us.registeruser(user);
		if(isregister)
		{
			return "login";
		}
		return "register";
	}

}
