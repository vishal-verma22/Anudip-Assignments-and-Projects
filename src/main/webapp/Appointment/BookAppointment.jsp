<%@ page import="java.util.List"%>
<%@ page import="com.anudip.hms.dto.AdminDto"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Book Appointment</title>

<link rel="stylesheet"
	href="/HospitalManagementSystem/CSS/AppointmentCSS/BookAppointment.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>

<body>

	<!-- ================= NAVBAR ================= -->

	<div class="navbar">

		<div class="logo">Patient Dashboard</div>

		<div class="page-title">Book Appointment</div>

	</div>


	<!-- ================= MAIN CONTENT ================= -->

	<div class="main-container">

		<!-- Back Button -->

		<a href="/HospitalManagementSystem/PatientController" class="back-btn">

			<i class="fa-solid fa-caret-left"></i> Back to Dashboard

		</a>
		<%
		String msg = (String) session.getAttribute("appointmentMessage");

		if (msg != null) {
		%>

		<div class="success-message">
			<i class="fa-solid fa-circle-check"></i> <span><%=msg%></span>
		</div>

		<%
		session.removeAttribute("appointmentMessage");
		}
		%>

		<!-- Heading -->

		<div class="heading">

			<h1>Book an Appointment</h1>

			<p>Select a doctor and enter your appointment details.</p>

		</div>


		<!-- ================= FORM ================= -->

		<form action="/HospitalManagementSystem/AppointmentController"
			method="POST" class="appointment-form">

			<!-- Action -->

			<input type="hidden" name="action" value="bookAppointment">


			<!-- Doctor -->

			<div class="form-group">

				<label for="doctor"> Select Doctor </label> <select id="doctor"
					name="doctorId" required>

					<option value="">-- Select Doctor --</option>


					<%
					List<AdminDto> doctors = (List<AdminDto>) request.getAttribute("doctors");

					if (doctors != null && !doctors.isEmpty()) {

						for (AdminDto doctor : doctors) {
					%>

					<option value="<%=doctor.getDoctorId()%>">
						<%=doctor.getDrName()%> -
						<%=doctor.getSpecialization()%> | Fee: ₹<%=doctor.getFees()%> |
						Experience:
						<%=doctor.getExperience()%> years | Available:
						<%=doctor.getAvailableDays()%> | Time:
						<%=doctor.getAvailableTiming()%>
					</option>
					<%
					}

					} else {
					%>

					<option value="" disabled>No doctors available</option>

					<%
					}
					%>

				</select>

			</div>


			<!-- Date and Time -->

			<div class="form-row">

				<!-- Date -->

				<div class="form-group">

					<label for="appointmentDate"> Appointment Date </label> <input
						type="date" id="appointmentDate" name="appointmentDate" required>

				</div>


				<!-- Time -->

				<div class="form-group">

					<label for="appointmentTime"> Appointment Time </label> <input
						type="time" id="appointmentTime" name="appointmentTime" required>

				</div>

			</div>


			<!-- Reason -->

			<div class="form-group">

				<label for="reason"> Reason for Visit </label>

				<textarea id="reason" name="reason"
					placeholder="Enter reason for your appointment"></textarea>

			</div>


			<!-- Button -->

			<div class="button-container">

				<button type="submit">Book Appointment</button>

			</div>

		</form>

	</div>

</body>
</html>