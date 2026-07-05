<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Transaction</title>

<link rel="stylesheet" href="/transaction.css">

</head>
<body>

<div class="transaction-container">

    <div class="transaction-card">

        <h2>Add Transaction</h2>
		
		<c:if test="${not empty msg}">
		    <div class="message">
		        ${msg}
		    </div>
		</c:if>

        <form:form action="/savetransaction"
                   method="post"
                   modelAttribute="transaction">

            <!-- Title -->
            <label>Title</label>
            <form:input path="title"
                        placeholder="Enter transaction title"/>
            <form:errors path="title" cssClass="error"/>

            <!-- Amount -->
            <label>Amount</label>
            <form:input path="amount"
                        type="number"
                        step="0.01"
                        placeholder="Enter amount"/>
            <form:errors path="amount" cssClass="error"/>

            <!-- Category -->
            <label>Category</label>
            <form:select path="category">

                <form:option value="">Select Category</form:option>

                <form:option value="Food">Food</form:option>
                <form:option value="Salary">Salary</form:option>
                <form:option value="Shopping">Shopping</form:option>
                <form:option value="Travel">Travel</form:option>
				<form:option value="Gave to Friend">Gave to Friend</form:option>
                <form:option value="Bills">Bills</form:option>
				<form:option value="Return From friend">Return From friend</form:option>
                <form:option value="Entertainment">Entertainment</form:option>
                <form:option value="Medical">Medical</form:option>
                <form:option value="Education">Education</form:option>
                <form:option value="Other">Other</form:option>

            </form:select>
            <form:errors path="category" cssClass="error"/>

            <!-- Type -->
            <label>Transaction Type</label>

            <div class="radio-group">

                <label>
                    <form:radiobutton path="type" value="Income"/>
                    Income
                </label>

                <label>
                    <form:radiobutton path="type" value="Expense"/>
                    Expense
                </label>

            </div>

            <form:errors path="type" cssClass="error"/>

            <!-- Date -->
            <label>Date</label>

            <form:input path="date"
                        type="date"/>

            <form:errors path="date" cssClass="error"/>

            <!-- Description -->
            <label>Description</label>

            <form:textarea path="description"
                           rows="4"
                           placeholder="Enter description (optional)"/>

            <button type="submit">
                Save Transaction
            </button>
			
			

        </form:form>
		
		<!-- Return to Dashboard Button -->
		<form action="/home" method="get">

		    <button type="submit" class="dashboard-btn">
		        ← Return to Dashboard
		    </button>

		</form>

    </div>

</div>

<jsp:include page="footer.jsp" />

</body>
</html>