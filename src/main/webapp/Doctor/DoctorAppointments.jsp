<%@ page import="java.util.List"%>
<%@ page import="com.anudip.hms.dto.DoctorDto"%>
<%@ page import="com.anudip.hms.dto.AppointmentDto"%>

<%
DoctorDto doctor = (DoctorDto) request.getAttribute("doctor");

String title = (String) request.getAttribute("title");

List<AppointmentDto> appointments = (List<AppointmentDto>) request.getAttribute("appointments");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title><%=title%> - Doctor Dashboard</title>

<link rel="stylesheet"
	href="/HospitalManagementSystem/CSS/DoctorCSS/DoctorAppointment.css">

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

			<li><a
				href="/HospitalManagementSystem/DoctorController?action=viewAppointments">

					<i class="fa-solid fa-calendar-days"></i> View Appointments

			</a></li>


			<!-- Pending -->

			<li><a
				href="/HospitalManagementSystem/DoctorController?action=pendingAppointments">

					<i class="fa-solid fa-clock"></i> Pending

			</a></li>


			<!-- Confirmed -->

			<li><a
				href="/HospitalManagementSystem/DoctorController?action=confirmedAppointments">

					<i class="fa-solid fa-circle-check"></i> Confirmed

			</a></li>


			<!-- Completed -->

			<li><a
				href="/HospitalManagementSystem/DoctorController?action=completedAppointments">

					<i class="fa-solid fa-check-double"></i> Completed

			</a></li>


			<!-- Cancelled -->

			<li><a
				href="/HospitalManagementSystem/DoctorController?action=cancelledAppointments">

					<i class="fa-solid fa-circle-xmark"></i> Cancelled

			</a></li>


			<!-- Profile -->

			<li><a
				href="/HospitalManagementSystem/DoctorController?action=profile">

					<i class="fa-solid fa-user"></i> My Profile

			</a></li>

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


		<!-- Page Heading -->

		<div class="page-header">

			<h1>

				<i class="fa-solid fa-calendar-days"></i>

				<%=title%>

			</h1>

			<p>Manage your appointments from here.</p>

		</div>



		<!-- =================================================
         APPOINTMENT TABLE
    ================================================= -->

		<div class="appointment-container">


			<%
			if (appointments == null || appointments.isEmpty()) {
			%>


			<!-- No Appointment -->

			<div class="no-appointments">

				<i class="fa-solid fa-calendar-xmark"></i>

				<h2>No Appointments Found</h2>

				<p>There are no appointments in this category.</p>

			</div>


			<%
			} else {
			%>


			<div class="table-wrapper">

				<table>


					<thead>

						<tr>

							<th>Appointment ID</th>

							<th>Patient Name</th>

							<th>Phone</th>

							<th>Date</th>

							<th>Time</th>

							<th>Reason</th>

							<th>Status</th>

							<th>Action</th>

						</tr>

					</thead>


					<tbody>


						<%
						for (AppointmentDto appointment : appointments) {
						%>


						<tr>


							<!-- Appointment ID -->

							<td><%=appointment.getAppointmentId()%></td>


							<!-- Patient Name -->

							<td><%=appointment.getPatientName()%></td>


							<!-- Patient Phone -->

							<td><%=appointment.getPatientPhone()%></td>



							<!-- Appointment Date -->

							<td><%=appointment.getAppointmentDate()%></td>


							<!-- Appointment Time -->

							<td><%=appointment.getAppointmentTime()%></td>


							<!-- Reason -->

							<td><%=appointment.getReason()%></td>


							<!-- Status -->

							<td><span class="status"> <%=appointment.getStatus()%>

							</span></td>


							<!-- Action -->

							<td>

								<div class="action-buttons">


									<%
									if ("Pending".equalsIgnoreCase(appointment.getStatus())) {
									%>

									<form action="/HospitalManagementSystem/DoctorController"
										method="POST">

										<input type="hidden" name="action" value="updateStatus">

										<input type="hidden" name="appointmentId"
											value="<%=appointment.getAppointmentId()%>"> <input
											type="hidden" name="status" value="Confirmed">

										<button type="submit" class="confirm-btn">

											<i class="fa-solid fa-check"></i> Confirm

										</button>

									</form>


									<form action="/HospitalManagementSystem/DoctorController"
										method="POST">

										<input type="hidden" name="action" value="updateStatus">

										<input type="hidden" name="appointmentId"
											value="<%=appointment.getAppointmentId()%>"> <input
											type="hidden" name="status" value="Cancelled">

										<button type="submit" class="cancel-btn">

											<i class="fa-solid fa-xmark"></i> Cancel

										</button>

									</form>


									<%
									} else if ("Confirmed".equalsIgnoreCase(appointment.getStatus())) {
									%>


									<form action="/HospitalManagementSystem/DoctorController"
										method="POST">

										<input type="hidden" name="action" value="updateStatus">

										<input type="hidden" name="appointmentId"
											value="<%=appointment.getAppointmentId()%>"> <input
											type="hidden" name="status" value="Completed">

										<button type="submit" class="complete-btn">

											<i class="fa-solid fa-check-double"></i> Complete

										</button>

									</form>


									<form action="/HospitalManagementSystem/DoctorController"
										method="POST">

										<input type="hidden" name="action" value="updateStatus">

										<input type="hidden" name="appointmentId"
											value="<%=appointment.getAppointmentId()%>"> <input
											type="hidden" name="status" value="Cancelled">

										<button type="submit" class="cancel-btn">

											<i class="fa-solid fa-xmark"></i> Cancel

										</button>

									</form>


									<%
									} else {
									%>

									<span class="no-action"> No Action </span>

									<%
									}
									%>


								</div>

							</td>


						</tr>


						<%
						}
						%>


					</tbody>

				</table>

			</div>


			<%
			}
			%>


		</div>


	</div>


</body>

</html>

