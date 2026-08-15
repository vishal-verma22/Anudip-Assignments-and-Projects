<%@ page import="com.anudip.hms.dto.AdminDto"%>
<%@ page import="java.time.LocalDateTime"%>
<%@ page import="java.time.format.DateTimeFormatter"%>
<%@ page import="java.util.List"%>



<html>
<head>
<title>Admin Dashboard</title>
<link rel="stylesheet"
	href="/HospitalManagementSystem/CSS/AdminCSS/AdminDashboard.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.3.0/css/all.min.css"
	integrity="sha512-ApSLB1Pd3/bZN8fWB/RG9YhN/7bd9Hkf3AGaE2mPfebjrxagjuBtx2GcgdqIlJkUzwylBo61r9Xa9NmgBI0swA=="
	crossorigin="anonymous" referrerpolicy="no-referrer" />

<script>
	// fun for sidebar opening and closing 
	function toggleSidebar() {
		document.querySelector(".Sidebar").classList.toggle("hide");
	}
</script>
</head>

<body>


	<%
	LocalDateTime time = LocalDateTime.now();
	int hour = time.getHour();

	DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd MMMM yyyy");
	DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm:ss a");
	DateTimeFormatter dayFormat = DateTimeFormatter.ofPattern("EEEE");

	String date = time.format(dateFormat);
	String t = time.format(timeFormat);
	String day = time.format(dayFormat);
	%>

	<!--============================================ NavBar ============================================-->

	<div class="navbar">

		<button class="toggle-btn" onclick="toggleSidebar()">
			<i class="fa-solid fa-bars"></i>

		</button>

		<span class="AdminDashbaord-logo">Admin Dashaboard</span> <span
			class="datetime"><%=day%>,<%=date%> </span>

	</div>


	<!-- Sidebar ke sath hide class isliye likhi hai
         kyunki page load hote hi sidebar closed rahe.
         Button click karne par hide class toggle hogi
         aur sidebar open ho jayega.
         Agar hide class nahi likhenge, to page load hote hi
         sidebar by default open rahega. -->

	<!--============================================ SideBar Menu ============================================-->
	<div class="Sidebar hide">
		<h1>Admin menu</h1>
		<ul class="Menu">
			<li><a
				href="/HospitalManagementSystem/adminController?action=profile">
					<i class="fa-solid fa-circle-user"></i> Profile
			</a></li>


			<li><a
				href="/HospitalManagementSystem/Admin/RegisterDoctorPage.jsp"> <i
					class="fa-solid fa-user-plus"></i> Add Dr
			</a></li>
			<li><a href="#"> <i class="fa-solid fa-gear"></i> Setting
			</a></li>
		<li>
    <a href="/HospitalManagementSystem/adminController?action=logout"
       class="logout-btn"
       onclick="return confirm('Are you sure you want to logout?');">
        <i class="fa-solid fa-right-from-bracket"></i>
        Logout
    </a>
</li>


		</ul>
	</div>

	<!-- ============================================Doctor search section ============================================ -->

	<form action="/HospitalManagementSystem/adminController" method="POST">
		<input type="hidden" name="action" value="search">
		<div class="searchBox-merge">

			<select id="SearchType" name="SearchType">
				<option value="doctorName">Doctor Name</option>
				<option value="doctorId">Doctor ID</option>
				<option value="specialist">Specialist</option>

			</select> <input type="text" name="SearchValue"
				placeholder="Enter search value">
			<button type="submit">
				<i class="fa-solid fa-magnifying-glass"></i>

			</button>
		</div>
	</form>

	<!-- ============================================ Dashboard Card============================================ -->

	<%
	int totalRegisterPatientCount = (int) session.getAttribute("totalRegisterPatientCount");
	int totalDoctorCount = (int) session.getAttribute("totalDoctorCount");
	int totalActivePatientCount = (int) session.getAttribute("totalActivePatientCount");

	%>

	<div class="card-container">

		<!-- Doctor Card -->

		<div class="card">
			<div class="card-icon"></div>

			<div class="card-title">
				<i class="fa-solid fa-user-doctor"></i>

				<h1>Total doctors</h1>
			</div>
			<div class="card-content">
				<h1><%=totalDoctorCount%></h1>
			</div>

		</div>

		<!-- total Register patient Card -->
		<div class="card">
			<div class="card-icon"></div>

			<div class="card-title">
				<i class="fa-solid fa-bed"></i>
				<h1>Total patient</h1>
			</div>
			<div class="card-content">
				<h1><%=totalRegisterPatientCount%></h1>
			</div>

		</div>
		<!-- Active patient Card -->
		<div class="card">
			<div class="card-icon"></div>

			<div class="card-title">
				<i class="fa-solid fa-person-circle-check"></i>

				<h1>Total Active patient</h1>
			</div>
			<div class="card-content">
				<h1><%=totalActivePatientCount %></h1>
			</div>

		</div>



	</div>

	<!-- ============================================ Search Result Display============================================ -->

	<div>

		<%
		List<AdminDto> result = (List<AdminDto>) request.getAttribute("result");
		if (result == null) {

			/*
			
			// Kuch nahi karna
			
			//when page load first time and when go and move to the dashbaord 
			//at that time show null if we not write this condn			
			*/
		} else if (result.isEmpty()) {

			String message = (String) request.getAttribute("message");
		%>
		<p class="not-found"><%=message%></p>
		<%
		} else {
		%>
		<table class="table-container">
			<tr>
				<th>Doctor Id</th>
				<th>Name</th>
				<th>Qualification</th>
				<th>Experience</th>
				<th>Specialization</th>
				<th>phone</th>
				<th>Registration No</th>
				<th>Created By Admin ID</th>
				<th>Action</th>


			</tr>

			<%
			for (AdminDto doctorInfo : result) {
			%>


			<tr>
				<td><%=doctorInfo.getDoctorId()%></td>
				<td><%=doctorInfo.getDrName()%></td>
				<td><%=doctorInfo.getQualification()%></td>
				<td><%=doctorInfo.getExperience()%></td>
				<td><%=doctorInfo.getSpecialization()%></td>
				<td><%=doctorInfo.getDrContact()%></td>
				<td><%=doctorInfo.getMedicalRegNo()%></td>
				<td><%=doctorInfo.getAdminId()%></td>
				<td>
					<!-- View --> <a
					href="/HospitalManagementSystem/adminController?action=viewDoctor&doctorId=<%=doctorInfo.getDoctorId()%>">
						View </a> <!-- Edit --> <a href="#"> Edit </a> <!-- Delete -->
					<form action="<%=request.getContextPath()%>/adminController"
						method="POST">

						<input type="hidden" name="action" value="deleteDoctor"> <input
							type="hidden" name="doctorId"
							value="<%=doctorInfo.getDoctorId()%>">

						<button type="submit"
							onclick="return confirm('Are you sure you want to delete this doctor?');">
							Delete</button>

					</form>

				</td>



			</tr>




			<%
			}
			%>
		</table>

		<%
		}
		%>





	</div>

	<!--  for showing delete alert box when  doctor delete sucessfully -->
	<%
	String deleteMessage = (String) session.getAttribute("deleteMessage");

	if (deleteMessage != null) {
	%>

	<script>
    alert("<%=deleteMessage%>
		");
	</script>

	<%
	session.removeAttribute("deleteMessage");
	}
	%>











</body>
</html>