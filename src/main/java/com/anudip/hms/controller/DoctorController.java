package com.anudip.hms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.anudip.hms.dto.AppointmentDto;
import com.anudip.hms.dto.DoctorDto;
import com.anudip.hms.dto.LoginPageDto;
import com.anudip.hms.service.AppointmentService;
import com.anudip.hms.service.DoctorService;
import com.anudip.hms.service.impl.AppointmentServiceImpl;
import com.anudip.hms.service.impl.DoctorServiceImpl;

@WebServlet("/DoctorController")
public class DoctorController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	DoctorService doctorService = new DoctorServiceImpl();

	AppointmentService appointmentService = new AppointmentServiceImpl();

	// =================================================
	// GET METHOD
	// =================================================

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("Doctor Controller GET");

		// =================================================
		// DOCTOR LOGIN CHECK
		// =================================================

		HttpSession session = req.getSession(false);

		if (session == null || session.getAttribute("LoginPageDoctorDto") == null) {

			resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

			return;
		}

		// GET LOGIN INFORMATION

		LoginPageDto loginData = (LoginPageDto) session.getAttribute("LoginPageDoctorDto");

		String email = loginData.getEmail();

		System.out.println("Doctor Email : " + email);

		// GET DOCTOR INFORMATION

		DoctorDto doctor = doctorService.getDoctorByEmail(email);

		// DOCTOR NOT FOUND

		if (doctor == null) {

			System.out.println("Doctor information not found.");

			session.invalidate();

			resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

			return;
			
		}

		
		// =================================================
		// APPOINTMENT COUNTS FOR DASHBOARD  CARD
		// =================================================

		int drId = doctor.getDoctorId();

		List<AppointmentDto> appoinment =
		        appointmentService.getAppointmentsByDoctorId(drId);

		int allCount = appoinment.size();

		int pendingCount = 0;
		int confirmedCount = 0;
		int completedCount = 0;
		int cancelledCount = 0;

		for (AppointmentDto appointment : appoinment) {

		    String status = appointment.getStatus();

		    if ("PENDING".equalsIgnoreCase(status)) {

		        pendingCount++;

		    } else if ("CONFIRMED".equalsIgnoreCase(status)) {

		        confirmedCount++;

		    } else if ("COMPLETED".equalsIgnoreCase(status)) {

		        completedCount++;

		    } else if ("CANCELLED".equalsIgnoreCase(status)) {

		        cancelledCount++;
		    }
		}


		// =================================================
		// SEND COUNTS TO JSP
		// =================================================
		req.setAttribute("allCount", allCount);
		req.setAttribute("pendingAppointmentCount", pendingCount);
		req.setAttribute("confirmedCountAppointmentCount", confirmedCount);
		req.setAttribute("completedCountAppointmentCount", completedCount);
		req.setAttribute("cancelledCountAppointmentCount", cancelledCount);

		System.out.println("=================================");
		System.out.println("All Appointments : " + allCount);
		System.out.println("Pending          : " + pendingCount);
		System.out.println("Confirmed        : " + confirmedCount);
		System.out.println("Completed        : " + completedCount);
		System.out.println("Cancelled        : " + cancelledCount);
		System.out.println("=================================");

		// GET ACTION

		String action = req.getParameter("action");
		
		// =================================================
		// LOGOUT
		// =================================================

		if ("logout".equals(action)) {

		    session.invalidate();

		    resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

		    return;
		}

		// DOCTOR INFORMATION JSP KO BHEJNA

		req.setAttribute("doctor", doctor);

		// VIEW ALL APPOINTMENTS

		if ("viewAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "All Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// PENDING APPOINTMENTS
		// =================================================

		if ("pendingAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"PENDING");

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Pending Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// CONFIRMED APPOINTMENTS
		// =================================================

		if ("confirmedAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"CONFIRMED");

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Confirmed Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// COMPLETED APPOINTMENTS
		// =================================================

		if ("completedAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"COMPLETED");

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Completed Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// CANCELLED APPOINTMENTS
		// =================================================

		if ("cancelledAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"CANCELLED");

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Cancelled Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// DOCTOR DASHBOARD
		// =================================================

		req.getRequestDispatcher("/Doctor/DoctorDashboard.jsp").forward(req, resp);

	}

	// =================================================
	// POST METHOD
	// =================================================

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("Doctor Controller POST");

		// =================================================
		// DOCTOR LOGIN CHECK
		// =================================================

		HttpSession session = req.getSession(false);

		if (session == null || session.getAttribute("LoginPageDoctorDto") == null) {

			resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

			return;
		}

		// =================================================
		// GET LOGIN INFORMATION
		// =================================================

		LoginPageDto loginData = (LoginPageDto) session.getAttribute("LoginPageDoctorDto");

		
		String email = loginData.getEmail();

		// =================================================
		// GET DOCTOR INFORMATION
		// =================================================

		DoctorDto doctor = doctorService.getDoctorByEmail(email);

		// =================================================
		// DOCTOR NOT FOUND
		// =================================================

		if (doctor == null) {

			session.invalidate();

			resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

			return;
		}

		// =================================================
		// GET ACTION
		// =================================================

		String action = req.getParameter("action");

		// =================================================
		// UPDATE APPOINTMENT STATUS
		// =================================================

		if ("updateStatus".equals(action)) {

			String appointmentIdParameter = req.getParameter("appointmentId");

			String status = req.getParameter("status");

			// =================================================
			// CHECK PARAMETERS
			// =================================================

			if (appointmentIdParameter == null || status == null) {

				resp.sendRedirect("/HospitalManagementSystem/DoctorController");

				return;
			}

			// =================================================
			// CONVERT APPOINTMENT ID
			// =================================================

			int appointmentId = Integer.parseInt(appointmentIdParameter);

			// =================================================
			// UPDATE STATUS
			// =================================================

			String result = appointmentService.updateAppointmentStatus(appointmentId, status);

			System.out.println("Appointment Status Update : " + result);

			// =================================================
			// SHOW ALL APPOINTMENTS AGAIN
			// =================================================

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);

			req.setAttribute("doctor", doctor);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "All Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// VIEW ALL APPOINTMENTS
		// =================================================

		if ("viewAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);

			req.setAttribute("doctor", doctor);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "All Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// PENDING APPOINTMENTS
		// =================================================

		if ("pendingAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"PENDING");

			req.setAttribute("doctor", doctor);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Pending Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// CONFIRMED APPOINTMENTS
		// =================================================

		if ("confirmedAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"CONFIRMED");

			req.setAttribute("doctor", doctor);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Confirmed Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// COMPLETED APPOINTMENTS
		// =================================================

		if ("completedAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"COMPLETED");

			req.setAttribute("doctor", doctor);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Completed Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// CANCELLED APPOINTMENTS
		// =================================================

		if ("cancelledAppointments".equals(action)) {

			int doctorId = doctor.getDoctorId();

			List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorIdAndStatus(doctorId,
					"CANCELLED");

			req.setAttribute("doctor", doctor);

			req.setAttribute("appointments", appointments);

			req.setAttribute("title", "Cancelled Appointments");

			req.getRequestDispatcher("/Doctor/DoctorAppointments.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// DOCTOR DASHBOARD
		// =================================================

		if ("dashboard".equals(action)) {

			req.setAttribute("doctor", doctor);

			req.getRequestDispatcher("/Doctor/DoctorDashboard.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// PROFILE
		// =================================================

		if ("profile".equals(action)) {

			req.setAttribute("doctor", doctor);

			req.getRequestDispatcher("/Doctor/DoctorProfile.jsp").forward(req, resp);

			return;
		}

		// =================================================
		// UNKNOWN ACTION
		// =================================================

		resp.sendRedirect("/HospitalManagementSystem/DoctorController");

	}

}