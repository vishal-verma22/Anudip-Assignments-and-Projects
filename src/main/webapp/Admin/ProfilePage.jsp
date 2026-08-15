<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.anudip.hms.dto.AdminDto"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Admin Profile</title>

<link rel="stylesheet"
      href="<%=request.getContextPath()%>/CSS/AdminCSS/ProfilePage.css">

</head>

<body>

<!-- ================= NAVBAR ================= -->

<div class="navbar">

    <span class="profile-logo">
        Admin Profile
    </span>

    <a href="<%=request.getContextPath()%>/adminController"
       class="back-btn">
        Back to Dashboard
    </a>

</div>


<%

AdminDto currentAdmin =
        (AdminDto) request.getAttribute("admin");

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
                <%=currentAdmin.getAdminName()%>
            </h1>

            <p>
                Admin Profile
            </p>

        </div>

    </div>


    <!-- ================= PERSONAL INFORMATION ================= -->

    <div class="section">

        <h2>Personal Information</h2>


        <div class="details-grid">


            <div class="detail-box">

                <label>Admin ID</label>

                <p>
                    <%=currentAdmin.getAdminId()%>
                </p>

            </div>


            <div class="detail-box">

                <label>Full Name</label>

                <p>
                    <%=currentAdmin.getAdminName()%>
                </p>

            </div>


            <div class="detail-box">

                <label>Phone Number</label>

                <p>
                    <%=currentAdmin.getAdminPhone()%>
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
                    <%=currentAdmin.getAdminEmail()%>
                </p>

            </div>


        </div>

    </div>


</div>

</body>

</html>