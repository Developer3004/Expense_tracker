
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<link rel="stylesheet" href="/login.css">
<video autoplay muted loop playsinline id="bg-video">
	
    <source src="/videos/login.mp4" type="video/mp4">
</video>

<div class="overlay"></div>

<div class="login-container">

    <div class="login-card">

        <h3> Expense Tracker</h3>

        <h2>Welcome Back</h2>

        <p class="subtitle">
            Login to manage your expenses and keep your finances on track.
        </p>
		
		<!-- Error Message -->
		       <c:if test="${not empty msg}">
		           <div class="error-message">
		               ${msg}
		           </div>
		       </c:if>

        <form action="/getlogin" method="post">

            <label>Username</label>
            <input type="text"
                   name="username"
                   placeholder="Enter your username"
                   required>

            <label>Password</label>
            <input type="password"
                   name="password"
                   placeholder="Enter your password"
                   required>

            <button type="submit">
                Login
            </button>

            <div class="register-link">
                Don't have an account?
                <a href="/register">Register</a>
            </div>

        </form>

    </div>
	
</div>

