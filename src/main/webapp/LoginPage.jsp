<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Hospital Management System</title>
    <link rel="stylesheet" href="CSS/LoginPage.css">
</head>
<body>

    <div class="login-container">
        <h2>MediCare HMS Login</h2>
        <form action="LoginPageController" method="post">
            <div class="input-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" required placeholder="Enter your email">
            </div>
            
            <div class="input-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required placeholder="Enter your password">
            </div>

            <button type="submit" class="login-btn">Login</button>
            <br><br> 
            <a href="LandingPage.html" class="back-to-home">🏠 Back to Home</a>    
            
        </form>
        <p class="register-link">Don't have an account? <a href="Patient/Register.jsp">Register here</a></p>
        
        <%String message=(String)request.getAttribute("message");
        
                		if(message!=null){
                			
                		
        %>
        
        <p style="color:red;font-weight:bold;text-align:center"><%= message %></p>
        <%} %>
        

</div>

</body>
</html>