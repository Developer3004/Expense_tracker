package com.example.expenseTracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.expenseTracker.Model.Transaction;
import com.example.expenseTracker.service.transactionService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class transactionController {
	@Autowired
	transactionService ts;
	@GetMapping("/transaction")
	public String gettransactionpage(Model model)
	{
		model.addAttribute("transaction", new Transaction());
		return "transaction";
	}
	
	@PostMapping("/savetransaction")
	public String addtransaction(@Valid @ModelAttribute("transaction") 
	Transaction transaction ,BindingResult result,Model model,HttpSession session)
	{
		Integer sessionUserId=(Integer)session.getAttribute("loggesId");
		
		if(result.hasErrors())
		{
			return "transaction";
		}
		
		boolean istransaction=ts.addtrans(transaction,sessionUserId);
		if(istransaction)
		{
			model.addAttribute("msg","Transaction added successfully");
			return "transaction";
		}
		model.addAttribute("msg","Something went Wrong!!");
		return "transaction";
	}
	
	

}
