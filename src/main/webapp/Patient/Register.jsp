<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Register - Hospital Management System</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/CSS/PatientCSS/Register.css">
</head>
<body>

	<div class="register-container">
		<h2>Create an Account</h2>
		<form action="<%=request.getContextPath()%>/PatientController"
			method="post">
			<div class="input-group">
				<label for="fullname">Full Name</label> <input type="text"
					id="fullname" name="fullname" required
					placeholder="Enter your full name">
			</div>

			<div class="input-group">
				<label for="email">Email Address</label> <input type="email"
					id="email" name="email" required placeholder="Enter your email">
			</div>
			<div class="input-group">
				<label for="phone">Phone Number</label> <input type="tel" id="phone"
					name="phone" required placeholder="Enter your phone number">
			</div>


			<div>
				<label style="font-weight: bold;">Gender</label>
				<div>
					<input type="radio" name="gender" value="Male"
						style="margin-right: 10px;"> Male <input type="radio"
						name="gender" value="Female" style="margin-right: 10px;">
					Female <input type="radio" name="gender" value="Other"
						style="margin-right: 10px;"> Other
				</div>
			</div>

			<div class="input-group">
				<label for="dob">Date of Birth</label> <input type="date" id="dob"
					name="dob">
			</div>


			<div class="input-group">
				<label for="password">Password</label> <input type="password"
					id="password" name="password" required
					placeholder="Create a password">
			</div>

			<div class="input-group">
				<label for="password">Confirm Password</label> <input
					type="password" id="password" name="Confirmpassword" required
					placeholder="Confirm password">
			</div>


			<button type="submit" class="register-btn">Register</button>
		</form>


		<p class="login-link">
			Already have an account? <a href="../LoginPage.jsp">Login here</a>
		</p>

		<%
		String message = (String) request.getAttribute("message");
		if (message != null) {
		%>
		<p style="color: red; font-weight: bold; text-align: center"><%=message%></p>
		<%
		}
		%>
	</div>

</body>
</html>


