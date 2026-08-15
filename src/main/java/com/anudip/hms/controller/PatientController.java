package com.anudip.hms.controller;

import com.anudip.hms.service.impl.PatientServiceImpl;

import java.util.List;
import com.anudip.hms.dto.AppointmentDto;
                                                                                                   
import com.anudip.hms.service.AppointmentService;
import com.anudip.hms.service.impl.AppointmentServiceImpl;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.anudip.hms.dto.LoginPageDto;
import com.anudip.hms.dto.PatientDto;
import com.anudip.hms.service.PatientService;

@WebServlet("/PatientController")
public class PatientController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	PatientService patientService = new PatientServiceImpl();
	AppointmentService appointmentService = new AppointmentServiceImpl();
	PatientDto PatientDto=new PatientDto();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    System.out.println("Patient Controller GET");

	    // =================================================
	    // PATIENT LOGIN CHECK
	    // =================================================

	    HttpSession session = req.getSession(false);

	    if (session == null ||
	        session.getAttribute("LoginPagePatientDto") == null) {

	        resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");
	        return;
	    }
	    

	 // =================================================
	 // LOGOUT
	 // =================================================

	 String action = req.getParameter("action");

	 if ("logout".equals(action)) {

	     session.invalidate();

	     resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

	     return;
	 }


		
	 // =================================================
	 // GET LOGGED-IN PATIENT INFORMATION
	 // =================================================

	 LoginPageDto loginData =
	         (LoginPageDto) session.getAttribute("LoginPagePatientDto");

	 String email = loginData.getEmail();

	 PatientDto patient =
	         patientService.getPatientByEmail(email);

	 int patientId = patient.getPatientId();


	 // =================================================
	 // GET PATIENT APPOINTMENTS
	 // =================================================

	 List<AppointmentDto> appointments =
	         appointmentService.getAppointmentsByPatientId(patientId);


	 // =================================================
	 // CALCULATE APPOINTMENT COUNTS
	 // =================================================
	 int totalAppointmentCount = appointments.size();

	 int pendingCount = 0;
	 int confirmCount = 0;

	 int completedCount = 0;
	 int cancelCount = 0;

	 int medicalRecordCount = 0;

	 for (AppointmentDto appointment : appointments) {

	     String status = appointment.getStatus();

	     if ("PENDING".equalsIgnoreCase(status)) {

	    	 pendingCount++;

	     } else if ("COMPLETED".equalsIgnoreCase(status)) {

	         completedCount++;
	     }
	     else if ("CONFIRMED".equalsIgnoreCase(status)) {

	    	 confirmCount++;

	     } 
	     else if ("CANCELLED".equalsIgnoreCase(status)) {

	    	 cancelCount++;

	     } 
	 }


	 // =================================================
	 // SEND COUNTS TO JSP
	 // =================================================
	 req.setAttribute("totalAppointmentCount", totalAppointmentCount);
	 req.setAttribute("pendingAppointmentCount", pendingCount);
	 req.setAttribute("confirmAppointmentCount", confirmCount);
	 req.setAttribute("cancelAppointmentCount", cancelCount);

	 req.setAttribute("completedCount", completedCount);
	 req.setAttribute("medicalRecordCount", medicalRecordCount);
	 
	
	    // =================================================
	    // CHECK ACTION
	    // =================================================



	    // =================================================
	    // PATIENT PROFILE
	    // =================================================

	    if ("profile".equals(action)) {

	        req.setAttribute("patient", patient);

	        req.setAttribute("email", email);

	        req.getRequestDispatcher(
	                "/Patient/PatientProfile.jsp")
	           .forward(req, resp);

	        return;
	    }

	    // =================================================
	    // PATIENT DASHBOARD
	    // =================================================

	    req.setAttribute("patient", patient);

	    req.getRequestDispatcher(
	            "/Patient/PatientDashboard.jsp")
	       .forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("Patient Controller POST");

		// =================================================
		// PATIENT REGISTRATION
		// =================================================
		String fullName = request.getParameter("fullname");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String gender = request.getParameter("gender");
		String dob = request.getParameter("dob");
		String password = request.getParameter("password");
		String confirmPassword = request.getParameter("Confirmpassword");

		PatientDto patient = new PatientDto(fullName, email, phone, gender, dob, password, confirmPassword);

		String isPatientAdded = patientService.addPatient(patient);

		// After successfully registration redirect to Login page
		if (isPatientAdded.equals("success")) {
			response.sendRedirect("LoginPage.jsp");
		} else {
			request.setAttribute("message", isPatientAdded);
			request.getRequestDispatcher("/Patient/Register.jsp").forward(request, response);

		}
	}
}