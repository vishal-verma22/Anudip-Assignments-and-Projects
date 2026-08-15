package com.anudip.hms.controller;

import java.util.List;
import com.anudip.hms.dto.LoginPageDto;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.anudip.hms.dto.AdminDto;
import com.anudip.hms.service.impl.AdminServiceImpl;
import com.anudip.hms.service.AdminService;

@WebServlet("/adminController")
public class AdminController extends HttpServlet {

	AdminService adminservice = new AdminServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Enter into GET Method");

		String action = req.getParameter("action");
		
		

		// =================================================
		// ADMIN LOGOUT
		// =================================================

		if ("logout".equals(action)) {

		    System.out.println("========== ADMIN LOGOUT ==========");

		    HttpSession session = req.getSession(false);

		    if (session != null) {
		        session.invalidate();

		        System.out.println("Admin session invalidated successfully");
		    }

		    resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");
		    return;
		}

		// to show the view page
		if ("viewDoctor".equals(action)) {

			int doctorId = Integer.parseInt(req.getParameter("doctorId"));
			AdminDto result = adminservice.getDoctorInformationById(doctorId);

			System.out.println(result.getDrName());
			System.out.println(result.getDoctorId());
			req.setAttribute("doctor", result);

			req.getRequestDispatcher("/Admin/Viewpage.jsp").forward(req, resp);

		}
		// =================================================
		// ADMIN PROFILE
		// =================================================

		else if ("profile".equals(action)) {

		    HttpSession session = req.getSession(false);

		    if (session == null) {
		        resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");
		        return;
		    }

		    Integer adminId = (Integer) session.getAttribute("adminId");

		    System.out.println("========== ADMIN PROFILE ==========");
		    System.out.println("Admin ID from Session : " + adminId);

		    if (adminId == null) {
		        System.out.println("Admin ID session me nahi mila.");

		        resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");
		        return;
		    }

		    AdminDto admin =
		            adminservice.getAdminById(adminId);

		    if (admin == null) {

		        System.out.println("Admin database me nahi mila.");
		        System.out.println("Admin ID : " + adminId);

		        req.setAttribute("message", "Admin information not found.");

		        req.getRequestDispatcher("/Admin/AdminDashboard.jsp")
		           .forward(req, resp);

		        return;
		    }

		    System.out.println("Admin ID    : " + admin.getAdminId());
		    System.out.println("Admin Name  : " + admin.getAdminName());
		    System.out.println("Admin Email : " + admin.getAdminEmail());
		    System.out.println("Admin Phone : " + admin.getAdminPhone());
		    System.out.println("===================================");

		    req.setAttribute("admin", admin);

		    req.getRequestDispatcher("/Admin/ProfilePage.jsp")
		       .forward(req, resp);

		    return;
		}

		// for getting total number of patient and doctor
		int totalRegisterPatientCount = adminservice.getTotalRegisterPatientCount();
		int totalActivePatientCount = adminservice.getTotalActivePatientCount();
		int totalDoctorCount = adminservice.getTotalDoctorCount();

		// existing session use karo (login ke time already bana hua hai)
		HttpSession session = req.getSession(false);
		if (session != null) {
			session.setAttribute("totalRegisterPatientCount", totalRegisterPatientCount);
			session.setAttribute("totalActivePatientCount", totalActivePatientCount);
			session.setAttribute("totalDoctorCount", totalDoctorCount);
		}

		// to show dashbaord when Get method hit
		req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Enter into Post Method");

		// for getting total number of patient and doctor
		int totalRegisterPatientCount = adminservice.getTotalRegisterPatientCount();
		int totalActivePatientCount = adminservice.getTotalActivePatientCount();
		int totalDoctorCount = adminservice.getTotalDoctorCount();
		// existing session use karo (login ke time already bana hua hai)
		HttpSession session = req.getSession(false);
		if (session != null) {
			session.setAttribute("totalRegisterPatientCount", totalRegisterPatientCount);
			session.setAttribute("totalActivePatientCount", totalActivePatientCount);
			session.setAttribute("totalDoctorCount", totalDoctorCount);
		}

		String action = req.getParameter("action");

		// =================================================
		// DELETE DOCTOR
		// =================================================

		if ("deleteDoctor".equals(action)) {

			try {

				int doctorId = Integer.parseInt(req.getParameter("doctorId"));

				String result = adminservice.deleteDoctor(doctorId);

				System.out.println(result);

				// Delete result ko session me store karo
				session.setAttribute("deleteMessage", result);

				// Dashboard par redirect
				response.sendRedirect("/HospitalManagementSystem/adminController");

				return;

			} catch (NumberFormatException e) {

				e.printStackTrace();

				req.setAttribute("message", "Invalid Doctor ID");

				req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);

				return;
			}
		}

		// =================================================
		// Registration doctor function
		// =================================================

		else if (action.equals("AddDoctor")) {

			String drName = req.getParameter("doctorName");
			String drEmail = req.getParameter("doctorEmail");
			String password = req.getParameter("password");
			String confirmPassword = req.getParameter("Confirmpassword");

			String drContact = req.getParameter("doctorPhone");

			String specialization = req.getParameter("specialization");
			String qualification = req.getParameter("qualification");
			String medicalRegNo = req.getParameter("regNo");
			double fees = Double.parseDouble(req.getParameter("DrFees"));
			;
			int experience = Integer.parseInt(req.getParameter("DrExperience"));
			// try {

			// } catch (NumberFormatException e) {
			// req.setAttribute("message", "field must be a valid number");
			// req.getRequestDispatcher("Admin/RegisterDoctorPage.jsp").forward(req,
			// response);
			// return;

			// }

			String availableTiming = req.getParameter("timings");
			String availableDays = req.getParameter("availableday");

			// getting admin id who creating the doctor

			// HttpSession session = req.getSession(false);
			Integer adminId = (Integer) session.getAttribute("adminId");

			AdminDto adminDto = new AdminDto(drName, drEmail, password, confirmPassword, drContact, specialization,
					qualification, experience, availableTiming, availableDays, fees, medicalRegNo);

			adminDto.setAdminId(adminId);

			String result = adminservice.addDoctor(adminDto);
			System.out.print(adminDto.getMedicalRegNo());

			if (result.equals("Doctor Added Sucessfully")) {
				session.setAttribute("message", result);
				response.sendRedirect("/HospitalManagementSystem/Admin/RegisterDoctorPage.jsp");

			} else {
				session.setAttribute("message", result);
				response.sendRedirect("/HospitalManagementSystem/Admin/RegisterDoctorPage.jsp");
				return;

			}
		}

		// Search doctor function

		else if (action.equals("search")) {
			String searchType = req.getParameter("SearchType");
			String searchValue = req.getParameter("SearchValue");

			// search by doctor id

			if (searchType.equals("doctorId")) {
				try {
					int drId = Integer.parseInt(searchValue);
					List<AdminDto> resultSet = adminservice.searchDoctorByID(drId);

					if (resultSet.isEmpty()) {
						// Search hua, lekin doctor nahi mila

						System.out.println("doctor not found");
						req.setAttribute("result", resultSet);

						req.setAttribute("message", "No doctor found matching your search");

						req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);
					} else {

						req.setAttribute("result", resultSet);
						req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);

					}

				} catch (NumberFormatException e) {

					System.out.println(e);

					req.setAttribute("message", "Doctor ID must be numeric.");
					req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);
					return;

				}

				// search by doctor name

			} else if (searchType.equals("doctorName")) {

				try {
					String drName = searchValue;
					List<AdminDto> resultSet = adminservice.searchDoctorByName(drName);

					if (resultSet.isEmpty()) {
						// Search hua, lekin doctor nahi mila

						System.out.println("doctor not found");
						req.setAttribute("result", resultSet);

						req.setAttribute("message", "No doctor found matching your search");
						req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);
					} else {

						req.setAttribute("result", resultSet);
						req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);

					}

				} catch (NumberFormatException e) {

					System.out.println(e);

					req.setAttribute("message", "Doctor ID must be numeric.");
					req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);
					return;

				}

				// search by doctor Specialization

			} else if (searchType.equals("specialist")) {

				try {
					String drSpecialist = searchValue;
					List<AdminDto> resultSet = adminservice.searchDoctorBySpecifiction(drSpecialist);

					if (resultSet.isEmpty()) {
						// Search hua, lekin doctor nahi mila

						System.out.println("doctor not found");
						req.setAttribute("result", resultSet);

						req.setAttribute("message", "No doctor found matching your search");
						req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);
					} else {

						req.setAttribute("result", resultSet);
						req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);

					}

				} catch (NumberFormatException e) {

					System.out.println(e);

					req.setAttribute("message", "Doctor ID must be numeric.");
					req.getRequestDispatcher("/Admin/AdminDashboard.jsp").forward(req, response);
					return;

				}
			}
		}
	}

}