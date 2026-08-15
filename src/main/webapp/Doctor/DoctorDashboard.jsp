<%@ page import="com.anudip.hms.dto.DoctorDto"%>

<%
DoctorDto doctor = (DoctorDto) request.getAttribute("doctor");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Doctor Dashboard</title>

<link rel="stylesheet"
	href="/HospitalManagementSystem/CSS/DoctorCSS/DoctorDashboard.css">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>


<body>


	<!-- =================================================
     NAVBAR
================================================= -->

	<div class="navbar">

		<div class="logo">

			<i class="fa-solid fa-user-doctor"></i> Doctor Dashboard

		</div>


		<div class="doctor-info">

			<span> Dr. <%=doctor.getDoctorName()%>
			</span> <span class="specialization"> <%=doctor.getSpecialization()%>
			</span>

		</div>

	</div>



	<!-- =================================================
     SIDEBAR
================================================= -->

	<div class="sidebar">

		<ul class="menu">


			<!-- Dashboard -->

			<li><a href="/HospitalManagementSystem/DoctorController"> <i
					class="fa-solid fa-house"></i> Dashboard

			</a></li>


			<!-- All Appointments -->

			<li>

				<form action="/HospitalManagementSystem/DoctorController"
					method="GET">

					<input type="hidden" name="action" value="viewAppointments">

					<button type="submit">

						<i class="fa-solid fa-calendar-days"></i> View Appointments

					</button>

				</form>

			</li>


			<!-- Pending -->

			<li>

				<form action="/HospitalManagementSystem/DoctorController"
					method="GET">

					<input type="hidden" name="action" value="pendingAppointments">

					<button type="submit">

						<i class="fa-solid fa-clock"></i> Pending

					</button>

				</form>

			</li>


			<!-- Confirmed -->

			<li>

				<form action="/HospitalManagementSystem/DoctorController"
					method="GET">

					<input type="hidden" name="action" value="confirmedAppointments">

					<button type="submit">

						<i class="fa-solid fa-circle-check"></i> Confirmed

					</button>

				</form>

			</li>


			<!-- Completed -->

			<li>

				<form action="/HospitalManagementSystem/DoctorController"
					method="GET">

					<input type="hidden" name="action" value="completedAppointments">

					<button type="submit">

						<i class="fa-solid fa-check-double"></i> Completed

					</button>

				</form>

			</li>


			<!-- Cancelled -->

			<li>

				<form action="/HospitalManagementSystem/DoctorController"
					method="GET">

					<input type="hidden" name="action" value="cancelledAppointments">

					<button type="submit">

						<i class="fa-solid fa-circle-xmark"></i> Cancelled

					</button>

				</form>

			</li>


			<!-- Profile 

			<li>

				<form action="/HospitalManagementSystem/DoctorController"
					method="GET">

					<input type="hidden" name="action" value="profile">

					<button type="submit">

						<i class="fa-solid fa-user"></i> My Profile

					</button>

				</form>

			</li>  -->


		</ul>


		<!-- Logout -->

		<div class="logout">

			<a href="/HospitalManagementSystem/DoctorController?action=logout">
				<i class="fa-solid fa-right-from-bracket"></i> Logout
			</a>

		</div>

	</div>



	<!-- =================================================
     MAIN CONTENT
================================================= -->

	<div class="main-container">


		<!-- Welcome -->

		<div class="welcome">

			<h1>
				Welcome, Dr.
				<%=doctor.getDoctorName()%>
			</h1>

			<p>Manage your appointments and patients from here.</p>

		</div>



		<!-- =================================================
         APPOINTMENT CARDS
    ================================================= -->
		<%
		int totalAppointment = (int) request.getAttribute("allCount");
		int pendingAppointmentCount = (int) request.getAttribute("pendingAppointmentCount");
		int confirmedCountAppointmentCount = (int) request.getAttribute("confirmedCountAppointmentCount");
		int completedCountAppointmentCount = (int) request.getAttribute("completedCountAppointmentCount");
		int cancelledCountAppointmentCount = (int) request.getAttribute("cancelledCountAppointmentCount");
		%>

		<div class="card-container">


			<!-- All -->

			<div class="card">

				<div class="card-icon">

					<i class="fa-solid fa-calendar-days"></i>

				</div>

				<div class="card-content">

					<h3>All Appointments</h3>

					<p><%=totalAppointment%></p>

				</div>

			</div>



			<!-- Pending -->

			<div class="card">

				<div class="card-icon">

					<i class="fa-solid fa-clock"></i>

				</div>

				<div class="card-content">

					<h3>Pending</h3>

					<p><%=pendingAppointmentCount%></p>

				</div>

			</div>



			<!-- Confirmed -->

			<div class="card">

				<div class="card-icon">

					<i class="fa-solid fa-circle-check"></i>

				</div>

				<div class="card-content">

					<h3>Confirmed</h3>

					<p><%=confirmedCountAppointmentCount%></p>

				</div>

			</div>



			<!-- Completed -->

			<div class="card">

				<div class="card-icon">

					<i class="fa-solid fa-check-double"></i>

				</div>

				<div class="card-content">

					<h3>Completed</h3>

					<p><%=completedCountAppointmentCount%></p>

				</div>

			</div>



			<!-- Cancelled -->

			<div class="card">

				<div class="card-icon">

					<i class="fa-solid fa-circle-xmark"></i>

				</div>

				<div class="card-content">

					<h3>Cancelled</h3>

					<p><%=cancelledCountAppointmentCount%></p>

				</div>

			</div>

		</div>



		<!-- =================================================
         DOCTOR INFORMATION
    ================================================= -->

		<div class="doctor-profile">

			<h2>

				<i class="fa-solid fa-user-doctor"></i> Doctor Information

			</h2>


			<div class="profile-grid">


				<div class="profile-item">

					<span>Doctor Name</span> <strong> Dr. <%=doctor.getDoctorName()%>
					</strong>

				</div>

				<div class="profile-item">

					<span>Email</span> <strong> <%=doctor.getEmail()%>
					</strong>

				</div>


				<div class="profile-item">

					<span>Contact</span> <strong> <%=doctor.getPhone()%>
					</strong>

				</div>



				<div class="profile-item">

					<span>Specialization</span> <strong> <%=doctor.getSpecialization()%>
					</strong>

				</div>


				<div class="profile-item">

					<span>Qualification</span> <strong> <%=doctor.getQualification()%>
					</strong>

				</div>


				<div class="profile-item">

					<span>Experience</span> <strong> <%=doctor.getExperience()%>
						Years
					</strong>

				</div>




				<div class="profile-item">

					<span>MedicalRegNo</span> <strong> <%=doctor.getMedicalRegNo()%>
					</strong>

				</div>
				<div class="profile-item">

					<span>Created By Admin Id</span> <strong> <%=doctor.getCreatedByAdminId()%>
					</strong>

				</div>
				<div class="profile-item">

					<span>Doctor ID</span> <strong> <%=doctor.getDoctorId()%>
					</strong>

				</div>

				<div class="profile-item">

					<span>Available Days</span> <strong> <%=doctor.getAvailableDays()%>
					</strong>

				</div>

				<div class="profile-item">

					<span>Available Timing</span> <strong> <%=doctor.getAvailableTiming()%>
					</strong>

				</div>

				<div class="profile-item">

					<span>Fees</span> <strong> <%=doctor.getFees()%>
					</strong>

				</div>



			</div>

		</div>


	</div>


</body>

</html>