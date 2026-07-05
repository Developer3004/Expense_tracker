<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Expense Tracker | Register</title>

<link rel="stylesheet" href="/register.css">

</head>
<body>

    <!-- Background Video -->
    <video autoplay muted loop playsinline id="bg-video">
        <source src="/videos/finance.mp4" type="video/mp4">
        Your browser does not support the video tag.
    </video>

    <!-- Dark Overlay -->
    <div class="overlay"></div>

    <!-- Registration Container -->
    <div class="register-container">

        <div class="right-panel">

            <form action="/getregister" method="post">

                <h3>💰 Expense Tracker</h3>

                <h2>Create Account</h2>

                <p class="subtitle">
                    Track your expenses, manage your budget, and achieve your financial goals.
                </p>

                <label>Full Name</label>
                <input type="text"
                       name="name"
                       placeholder="Enter your full name"
                       required>

                <label>Email Address</label>
                <input type="email"
                       name="email"
                       placeholder="Enter your email"
                       required>
					   
					   <label>Monthly Income</label>
					    <input type="number"
					        name="monthlyIncome"
					       placeholder="Enter your Monthly Income"
					            required>

                <label>Username</label>
                <input type="text"
                       name="username"
                       placeholder="Choose a username"
                       required>

                <label>Password</label>
                <input type="password"
                       name="password"
                       placeholder="Create a password"
                       required>

                <button type="submit">
                    Create Account
                </button>

                <div class="login-link">
                    Already have an account?
                    <a href="/login">Login</a>
                </div>

            </form>

        </div>

    </div>

</body>
</html>