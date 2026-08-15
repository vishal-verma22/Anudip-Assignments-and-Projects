package com.anudip.hms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.anudip.hms.dto.LoginPageDto;
import com.anudip.hms.service.LoginPageService;
import com.anudip.hms.service.impl.LoginPageServiceImpl;

@WebServlet("/LoginPageController")
public class LoginPageController extends HttpServlet {

	LoginPageService loginPageService = new LoginPageServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("Get Method called");

		resp.sendRedirect("/HospitalManagementSystem/LoginPage.jsp");

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("Post Method called");

		String email = req.getParameter("email");
		String password = req.getParameter("password");

		LoginPageDto LoginPageData = new LoginPageDto(email, password);

		String result = loginPageService.AuthenticateUser(LoginPageData);
		// creating session so  that har kisi ka info uske dashbaord pe  accessible ho
		System.out.println("LOGIN RESULT = " + result);
		HttpSession session = req.getSession();

		if (result.equals("patient")) {
			session.setAttribute("LoginPagePatientDto", LoginPageData);
			resp.sendRedirect("PatientController");

		} else if (result.equals("Doctor")) {
		    System.out.println("DOCTOR LOGIN BLOCK");

			session.setAttribute("LoginPageDoctorDto", LoginPageData);

			resp.sendRedirect("DoctorController");

		} else if (result.equals("Admin")) {

			System.out.println("Admin id get from user==> " + LoginPageData.getAdminId());
			session.setAttribute("LoginPageAdminDto", LoginPageData);
			session.setAttribute("adminId", LoginPageData.getAdminId());

			resp.sendRedirect("adminController");

		} else

		{
			req.setAttribute("message", result);
			req.getRequestDispatcher("LoginPage.jsp").forward(req, resp);
		}

	}

}
