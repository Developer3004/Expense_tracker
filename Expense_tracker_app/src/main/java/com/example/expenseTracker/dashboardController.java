package com.example.expenseTracker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.expenseTracker.Model.Transaction;
import com.example.expenseTracker.Model.User;
import com.example.expenseTracker.service.dashboardService;
import com.example.expenseTracker.service.transactionService;
import com.fasterxml.jackson.databind.ObjectMapper; // Ensure this is imported

import jakarta.servlet.http.HttpSession;

@Controller
public class dashboardController {
	@Autowired
	dashboardService ds;
	
	@Autowired
	transactionService ts;
	
	@Autowired
	Transaction t;
	
	@GetMapping("/home")
	public String getDashboardPage(Model model, HttpSession session) {
	    Integer userId = (Integer) session.getAttribute("loggesId");
	   

	    User u = ds.getUserById(userId);
	    if(u==null)
	    {
	        session.invalidate();
	        return "redirect:/login";
	    }
	    
	    
	    double transactionIncome = ts.getIncomeSum(userId);
	    double transactionExpense = ts.getExpenseSum(userId);
	    
	    List<Transaction>transactions=ts.getTransactionsByUserId(userId);
	    
	    
	    double totalIncome = u.getMonthlyIncome() + transactionIncome;
	    double currentBalance = u.getMonthlyIncome();
	    double totalExpense=transactionExpense;
	    if(transactionExpense!=0)
	    {
	    	 currentBalance-=totalExpense;
	    }
	     if(transactionIncome!=0)
	    {
	     	currentBalance+=ts.getIncomeSum(userId);
	    }
	    
	    
	    model.addAttribute("totalIncome", totalIncome);
	    model.addAttribute("totalExpense", totalExpense);
	    model.addAttribute("currentBalance", currentBalance);
	    model.addAttribute("transactions",transactions);
	    
	    return "home";
	}
	
	
	
	@GetMapping("/logout")
	public String getlogout(HttpSession session)
	{
		session.invalidate();
		return "redirect:/login";
	}
	
	@GetMapping("/dashform")
	public String getdashboradpage(Model model)
	{
		
		return "dashform";
		
	}
	
	

	@GetMapping("/dashboard")
	public String getDashboardPage(
	    @RequestParam(required = false) String category,
	    @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	    @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	    Model model, HttpSession session) {

	    Integer userid = (Integer) session.getAttribute("loggesId");
	    User u = ds.getUserById(userid);
	    if (u == null) { session.invalidate(); return "redirect:/login"; }

	    // 1. Fetch Data
	    List<Transaction> filteredList = ts.getUserByDateAndCategory(userid, category, startDate, endDate);
	    if (filteredList == null) filteredList = new ArrayList<>();
	    
	    List<Transaction> allTimeList = ts.getTransactionsByUserId(userid);
	    if (allTimeList == null) allTimeList = new ArrayList<>();
	    
	    // 2. Logic Calculations (Filtered)
	    double filteredIncome = 0;
	    double filteredExpense = 0;
	    for (Transaction t : filteredList) {
	        if ("Income".equals(t.getType())) filteredIncome += t.getAmount();
	        else if ("Expense".equals(t.getType())) filteredExpense += t.getAmount();
	    }

	    model.addAttribute("totalIncome", u.getMonthlyIncome() + filteredIncome);
	    model.addAttribute("totalExpense", filteredExpense);
	    model.addAttribute("currentBalance", (u.getMonthlyIncome() + filteredIncome) - filteredExpense);
	    model.addAttribute("transactions", filteredList);
	    
	    // 3. Create 4 Maps (Filtered/Overall x Income/Expense)
	    try {
	        Map<String, Double> incF = new HashMap<>(), expF = new HashMap<>();
	        Map<String, Double> incA = new HashMap<>(), expA = new HashMap<>();

	        for (Transaction t : filteredList) {
	            if ("Income".equals(t.getType())) incF.put(t.getCategory(), incF.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
	            else expF.put(t.getCategory(), expF.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
	        }
	        for (Transaction t : allTimeList) {
	            if ("Income".equals(t.getType())) incA.put(t.getCategory(), incA.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
	            else expA.put(t.getCategory(), expA.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
	        }

	        ObjectMapper mapper = new ObjectMapper();
	        model.addAttribute("incF", mapper.writeValueAsString(incF));
	        model.addAttribute("expF", mapper.writeValueAsString(expF));
	        model.addAttribute("incA", mapper.writeValueAsString(incA));
	        model.addAttribute("expA", mapper.writeValueAsString(expA));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return "dashboard";
	}

}
