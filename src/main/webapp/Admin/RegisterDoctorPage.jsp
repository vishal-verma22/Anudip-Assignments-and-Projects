<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register doctor page</title>
<link rel="stylesheet"
	href="/HospitalManagementSystem/CSS/AdminCSS/RegisterDoctor.css"></link>
</head>
<body>

	<!--  ============NavBar =============== -->
	<div class="navbar">
		<span class="navbar-title">Hospital Management System</span>
	</div>

	<%
		

			String message = (String) session.getAttribute("message");
			if (message != null) {
				/* session ka value pehle msg variable me stroe kiya phir sessionka value clear kiya */
				session.removeAttribute("message");

			}

		if (message != null) {
		%>
<div class="message">
    <%= message %>
</div>
		<%
		}
		%>

	<form action="/HospitalManagementSystem/adminController" method="POST">
		<input type="hidden" name="action" value="AddDoctor">
		<div class="form-box">
			<div class="form-title">DOCTOR REGISTRATION FORM</div>


			<div class="form-row">
				<input type="text" name="doctorName" placeholder="Enter Doctor Name"
					required> <input type="email" name="doctorEmail"
					placeholder="Email" required>
			</div>
			<div class="form-row">
				<div class="form-radio">
					<label> Male <input type="radio" name="gender"
						value="Male">
					</label> <label> Female <input type="radio" name="gender"
						value="Female">
					</label> <label> Other <input type="radio" name="gender"
						value="Other">
					</label>
				</div>

				<input type="date" placeholder="Select DOB" required>
			</div>

			<div class="form-row">
				<input type="number" name="doctorPhone" placeholder="Phone Number"
					required> <input type="text" name="regNo"
					placeholder="Medical RegNo" required>

			</div>

			<div class="form-row">
				<input type="password" name="password" placeholder="Enter Password"
					required> <input type="password" name="Confirmpassword"
					placeholder="Confirm Password" required>
			</div>

			<div class="form-row">
				<input type="text" name="specialization"
					placeholder="Specialization" required> <input type="text"
					name="qualification" placeholder="Qualification" required>
			</div>

			<div class="form-row">
				<input type="number" name="DrExperience" placeholder="Experience"
					required> <input type="number" name="DrFees"
					placeholder="Consultant Fees" required>
			</div>

			<div class="form-row">
				<input type="text" name="timings" placeholder="Available Day"
					required> <input type="text" name="availableday"
					placeholder="Available Time" required>
			</div>

			<button type="submit">Register Doctor</button>
<a href="/HospitalManagementSystem/Admin/AdminDashboard.jsp" class="back-btn">
    Back
</a>

		</div>



	</form>
	
		

</body>
</html>