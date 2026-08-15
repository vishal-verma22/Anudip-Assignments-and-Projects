<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.anudip.hms.dto.PatientDto"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Patient Profile</title>

<link rel="stylesheet"
      href="<%=request.getContextPath()%>/CSS/PatientCSS/PatientProfile.css">

</head>


<body>


<!-- ================= NAVBAR ================= -->

<div class="navbar">

    <span class="profile-logo">
        Patient Profile
    </span>

    <a href="<%=request.getContextPath()%>/PatientController"
       class="back-btn">
        Back to Dashboard
    </a>

</div>


<%

PatientDto currentPatient =
        (PatientDto) request.getAttribute("patient");

%>


<!-- ================= PROFILE CONTAINER ================= -->

<div class="profile-container">


    <!-- Profile Heading -->

    <div class="profile-header">

        <div class="profile-icon">
            👤
        </div>

        <div>

            <h1>
                <%=currentPatient.getFullName()%>
            </h1>

            <p>
                Patient Profile
            </p>

        </div>

    </div>


    <!-- ================= PERSONAL INFORMATION ================= -->

    <div class="section">

        <h2>Personal Information</h2>


        <div class="details-grid">


            <div class="detail-box">

                <label>Patient ID</label>

                <p>
                    <%=currentPatient.getPatientId()%>
                </p>

            </div>


            <div class="detail-box">

                <label>Full Name</label>

                <p>
                    <%=currentPatient.getFullName()%>
                </p>

            </div>


            <div class="detail-box">

                <label>Gender</label>

                <p>
                    <%=currentPatient.getGender()%>
                </p>

            </div>


            <div class="detail-box">

                <label>Date of Birth</label>

                <p>
                    <%=currentPatient.getDob()%>
                </p>

            </div>


            <div class="detail-box">

                <label>Phone Number</label>

                <p>
                    <%=currentPatient.getPhoneNo()%>
                </p>

            </div>


        </div>

    </div>


    <!-- ================= ACCOUNT INFORMATION ================= -->

    <div class="section">

        <h2>Account Information</h2>


        <div class="details-grid">


            <div class="detail-box">

                <label>Email</label>

                <p>
                    <%=currentPatient.getEmailAddress()%>
                </p>

            </div>


           


        </div>

    </div>


</div>


</body>

</html>