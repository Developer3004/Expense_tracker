<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Expense Analytics</title>
    <link rel="stylesheet" href="/dashboard.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
    <div class="container">
        <h1>Analytics Report: <span>${empty param.category ? 'All Categories' : param.category}</span></h1>
        
        <div class="summary-section" style="display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; margin-bottom: 30px;">
            <div class="summary-card"><h3>Total Income</h3><h2>₹ ${totalIncome}</h2></div>
            <div class="summary-card"><h3>Total Expense</h3><h2>₹ ${totalExpense}</h2></div>
            <div class="summary-card"><h3>Current Balance</h3><h2>₹ ${currentBalance}</h2></div>
        </div>

        <div class="content" style="display: grid; grid-template-columns: 1fr 1fr; gap: 20px; margin-bottom: 30px;">
            <div class="transaction-table"><h2>Filtered Income</h2><canvas id="incF" style="max-height: 300px;"></canvas></div>
            <div class="transaction-table"><h2>Filtered Expense</h2><canvas id="expF" style="max-height: 300px;"></canvas></div>
            <div class="transaction-table"><h2>Overall Income</h2><canvas id="incA" style="max-height: 300px;"></canvas></div>
            <div class="transaction-table"><h2>Overall Expense</h2><canvas id="expA" style="max-height: 300px;"></canvas></div>
        </div>

        <div class="transaction-table">
            <h2>Transaction Details</h2>
            <table>
                <thead><tr><th>Date</th><th>Type</th><th>Title</th><th>Category</th><th>Description</th><th>Amount</th></tr></thead>
                <tbody>
                    <c:forEach var="txn" items="${transactions}">
                        <tr>
                            <td>${txn.date}</td>
							<td>${txn.type}</td>
                            <td>${txn.title}</td>
                            <td>${txn.category}</td>
                            <td>${txn.description}</td>
                            <td>₹ ${txn.amount}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
           <a href="/home" class="back-btn">← Back to Home</a>
        </div>
    </div>

    <script>
        function createPie(id, dataMap) {
            const ctx = document.getElementById(id);
            if (!ctx) return;
            const labels = Object.keys(dataMap);
            const values = Object.values(dataMap);
            if (labels.length === 0) return;
            
            new Chart(ctx, {
                type: 'pie',
                data: {
                    labels: labels,
                    datasets: [{
                        data: values,
                        backgroundColor: ['#f87171', '#38bdf8', '#22c55e', '#fbbf24', '#a78bfa']
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false,
                    plugins: { legend: { labels: { color: '#ffffff', font: { size: 14 } } } }
                }
            });
        }

        // Render the 4 JSON objects passed from Controller
        createPie('incF', ${incF});
        createPie('expF', ${expF});
        createPie('incA', ${incA});
        createPie('expA', ${expA});
    </script>
	
	<jsp:include page="footer.jsp" />
</body>
</html>