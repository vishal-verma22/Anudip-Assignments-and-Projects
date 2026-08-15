<%@ page import="java.util.List"%>
<%@ page import="com.anudip.hms.dto.AppointmentDto"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>My Appointments</title>

<link rel="stylesheet"
      href="/HospitalManagementSystem/CSS/AppointmentCSS/ViewBookedAppointment.css">

<link rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>

<body>

    <!-- Navbar -->

    <div class="navbar">

        <div class="logo">
            Patient Dashboard
        </div>

        <div class="page-title">
            My Appointments
        </div>

    </div>


    <!-- Main -->

    <div class="main-container">

        <!-- Back -->

        <a href="/HospitalManagementSystem/PatientController"
           class="back-btn">

            <i class="fa-solid fa-caret-left"></i>

            Back to Dashboard

        </a>


        <div class="heading">

            <h1>My Appointments</h1>

            <p>
                View all your booked appointments.
            </p>

        </div>


        <%
        List<AppointmentDto> appointments =
                (List<AppointmentDto>)
                request.getAttribute("appointments");

        if (appointments != null && !appointments.isEmpty()) {
        %>


        <div class="appointment-table-container">

            <table>

                <thead>

                    <tr>

                        <th>Doctor</th>

                        <th>Specialization</th>

                        <th>Date</th>

                        <th>Time</th>

                        <th>Reason</th>

                        <th>Status</th>

                    </tr>

                </thead>


                <tbody>

                <%
                for (AppointmentDto appointment : appointments) {
                %>

                    <tr>

                        <td>
                            Dr. <%=appointment.getDoctorName()%>
                        </td>

                        <td>
                            <%=appointment.getSpecialization()%>
                        </td>

                        <td>
                            <%=appointment.getAppointmentDate()%>
                        </td>

                        <td>
                            <%=appointment.getAppointmentTime()%>
                        </td>

                        <td>
                            <%=appointment.getReason()%>
                        </td>

                        <td>

                            <span class="status
                                <%=appointment.getStatus().toLowerCase()%>">

                                <%=appointment.getStatus()%>

                            </span>

                        </td>

                    </tr>

                <%
                }
                %>

                </tbody>

            </table>

        </div>


        <%
        } else {
        %>


        <div class="no-appointment">

            <i class="fa-solid fa-calendar-xmark"></i>

            <h2>No Appointments Found</h2>

            <p>
                You have not booked any appointments yet.
            </p>

            <a href="/HospitalManagementSystem/AppointmentController">
                Book Appointment
            </a>

        </div>


        <%
        }
        %>

    </div>

</body>

</html>