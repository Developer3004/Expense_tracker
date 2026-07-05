<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

	<!DOCTYPE html>
	<html>

	<head>
		<meta charset="UTF-8">
		<title>Expense Tracker | dashform</title>

		<link rel="stylesheet" href="/dashform.css">

	</head>

	<form action="/dashboard" method="GET" class="filter-form">
	    <div class="form-group">
	        <label>Category</label>
	        <select name="category">
	            <option value="">Select Category</option>
	            <option value="Food">Food</option>
	            <option value="Salary">Salary</option>
	            <option value="Shopping">Shopping</option>
	            <option value="Travel">Travel</option>
	            <option value="Gave to Friend">Gave to Friend</option>
				<option value="Return From friend">Return From friend</option>
	            <option value="Bills">Bills</option>
	            <option value="Entertainment">Entertainment</option>
	            <option value="Medical">Medical</option>
	            <option value="Education">Education</option>
	            <option value="Other">Other</option>
	        </select> 
	    </div>

	    <div class="form-group">
	        <label>Start Date</label>
	        <input type="date" name="startDate" class="date-input" />
	    </div>

	    <div class="form-group">
	        <label>End Date</label>
	        <input type="date" name="endDate" class="date-input" />
	    </div>

	    <button type="submit" class="filter-btn">Apply Filter</button>
	</form>
	
	