<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Expense Tracker Dashboard</title>

<link rel="stylesheet" href="/home.css">

</head>

<body>

<!-- Background Video -->

<video autoplay muted loop playsinline id="bg-video">
    <source src="/videos/dashboard.mp4" type="video/mp4">
</video>

<div class="overlay"></div>

<div class="container">

<header class="dashboard-header">

<div>

<h1>💰 Expense Tracker</h1>

<p>Welcome back, ${user.name}</p>

</div>



<%-- Button Group Wrapper --%>
    <div class="header-actions">
        <a href="/dashform" class="dashform-btn">Dashboard</a>
        <a href="/logout" class="logout-btn">Logout</a>
    </div>

</header>





<%-- 3. Logic for the Warning Alert --%>
<c:if test="${totalIncome > 0}">
    <c:choose>
        <%-- First priority: Balance is exactly zero --%>
        <c:when test="${currentBalance == 0}">
            <div class="alert-danger">
                ⚠️ Warning: Your current balance is ₹0! You have no funds remaining.
            </div>
        </c:when>
        
       
    </c:choose>
</c:if>

<div class="summary-section">
    <div class="summary-card income">
        <h3>Total Income</h3>
        <h2>₹ ${totalIncome}</h2>
    </div>

    <div class="summary-card expense">
        <h3>Total Expense</h3>
        <h2>₹ ${totalExpense}</h2>
    </div>

    <div class="summary-card balance">
        <h3>Current Balance</h3>
        <h2>₹ ${currentBalance}</h2>
    </div>
</div>
</div>

<div class="content">

<div class="transaction-table">

<h2>Recent Transactions</h2>

<table>

<thead>

<tr>

<th>Date</th>

<th>Title</th>

<th>Category</th>

<th>Amount</th>

</tr>

</thead>

<tbody>

<c:forEach var="txn" items="${transactions}">

<tr>

<td>${txn.date}</td>

<td>${txn.title}</td>

<td>${txn.category}</td>

<td class="${txn.type=='Income'?'income-text':'expense-text'}">

${txn.type=='Income'?'+':'-'} ₹ ${txn.amount}

</td>

</tr>

</c:forEach>

</tbody>
s
</table>

</div>

<div class="action-card">

<div class="icon">

💸

</div>

<h2>Add New Transaction</h2>

<p>

Record your latest income or expense.

</p>

<a href="/transaction">

+ Add Transaction

</a>

</div>

</div>

</div>

<jsp:include page="footer.jsp" />
</body>

</html>