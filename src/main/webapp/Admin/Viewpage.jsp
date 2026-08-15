<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.anudip.hms.dto.AdminDto"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Doctor Details</title>

<link rel="stylesheet"
    href="<%=request.getContextPath()%>/CSS/AdminCSS/Viewpage.css">

</head>


<body>


<%

AdminDto doctorResult =
        (AdminDto) request.getAttribute("doctor");

%>


<!-- ================= NAVBAR ================= -->

<div class="navbar">

    <h1>Doctor Details</h1>

    <a href="<%=request.getContextPath()%>/adminController">
        Back to Dashboard
    </a>

</div>


<!-- ================= MAIN CONTAINER ================= -->

<div class="doctor-container">


    <!-- Doctor Header -->

    <div class="doctor-header">

        <div class="doctor-icon">
            👨‍⚕️
        </div>

        <div>

            <h2>
                Dr. <%=doctorResult.getDrName()%>
            </h2>

            <p>
                <%=doctorResult.getSpecialization()%>
            </p>

        </div>

    </div>



    <!-- ================= BASIC INFORMATION ================= -->

    <div class="section">

        <h2>Basic Information</h2>

        <div class="details-grid">


            <div class="detail-box">

                <span class="label">
                    Doctor ID
                </span>

                <span class="value">
                    <%=doctorResult.getDoctorId()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Doctor Name
                </span>

                <span class="value">
                    <%=doctorResult.getDrName()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Email
                </span>

                <span class="value">
                    <%=doctorResult.getDrEmail()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Phone Number
                </span>

                <span class="value">
                    <%=doctorResult.getDrContact()%>
                </span>

            </div>


        </div>

    </div>



    <!-- ================= PROFESSIONAL INFORMATION ================= -->

    <div class="section">

        <h2>Professional Information</h2>

        <div class="details-grid">


            <div class="detail-box">

                <span class="label">
                    Specialization
                </span>

                <span class="value">
                    <%=doctorResult.getSpecialization()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Qualification
                </span>

                <span class="value">
                    <%=doctorResult.getQualification()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Experience
                </span>

                <span class="value">
                    <%=doctorResult.getExperience()%> Years
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Medical Registration No
                </span>

                <span class="value">
                    <%=doctorResult.getMedicalRegNo()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Consultant Fees
                </span>

                <span class="value">
                    ₹ <%=doctorResult.getFees()%>
                </span>

            </div>


        </div>

    </div>



    <!-- ================= AVAILABILITY ================= -->

    <div class="section">

        <h2>Availability</h2>

        <div class="details-grid">


            <div class="detail-box">

                <span class="label">
                    Available Days
                </span>

                <span class="value">
                    <%=doctorResult.getAvailableDays()%>
                </span>

            </div>


            <div class="detail-box">

                <span class="label">
                    Available Time
                </span>

                <span class="value">
                    <%=doctorResult.getAvailableTiming()%>
                </span>

            </div>


        </div>

    </div>



    <!-- ================= ADMIN INFORMATION ================= -->

    <div class="section">

        <h2>System Information</h2>

        <div class="details-grid">


            <div class="detail-box">

                <span class="label">
                    Created By Admin ID
                </span>

                <span class="value">
                    <%=doctorResult.getAdminId()%>
                </span>

            </div>


        </div>

    </div>



    <!-- ================= ACTION BUTTONS ================= -->

    <div class="action-buttons">

        <a href="<%=request.getContextPath()%>/adminController"
           class="back-btn">
            Back
        </a>

        <a href="#"
           class="edit-btn">
            Edit Doctor
        </a>

    </div>


</div>


</body>

</html>