package com.anudip.hms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.anudip.hms.dto.AppointmentDto;
import com.anudip.hms.dto.LoginPageDto;
import com.anudip.hms.dto.PatientDto;

import com.anudip.hms.service.AppointmentService;
import com.anudip.hms.service.PatientService;

import com.anudip.hms.service.impl.AppointmentServiceImpl;
import com.anudip.hms.service.impl.PatientServiceImpl;


import java.util.List;

import com.anudip.hms.dto.AdminDto;
import com.anudip.hms.service.AdminService;
import com.anudip.hms.service.impl.AdminServiceImpl;

@WebServlet("/AppointmentController")
public class AppointmentController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    AppointmentService appointmentService =
            new AppointmentServiceImpl();

    PatientService patientService =
            new PatientServiceImpl();

    AdminService adminService = new AdminServiceImpl();

    // =================================================
    // GET METHOD
    // =================================================

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("Appointment Controller GET");

        HttpSession session = req.getSession(false);

        // Login check
        if (session == null ||
            session.getAttribute("LoginPagePatientDto") == null) {

            resp.sendRedirect(
                "/HospitalManagementSystem/LoginPage.jsp"
            );

            return;
        }
        
        
        String action = req.getParameter("action");

        if ("viewAppointment".equals(action)) {

            LoginPageDto loginData =
                (LoginPageDto) session.getAttribute("LoginPagePatientDto");

            String email = loginData.getEmail();

            PatientDto patient =
                patientService.getPatientByEmail(email);

            int patientId = patient.getPatientId();

            List<AppointmentDto> appointments =
                appointmentService.getAppointmentsByPatientId(patientId);

            req.setAttribute("appointments", appointments);
           
            req.getRequestDispatcher(
                "/Appointment/ViewBookedAppointment.jsp"
            ).forward(req, resp);

            return;
        }
        
        // ==========================================
        // FETCH ALL DOCTORS
        // ==========================================

        List<AdminDto> doctors = adminService.getAllDoctors();

        // Doctors ko JSP ke request me bhejna
        req.setAttribute("doctors", doctors);

        // Appointment page open
        req.getRequestDispatcher(
            "/Appointment/BookAppointment.jsp"
        ).forward(req, resp);
        
      
      
    }


    // =================================================
    // POST METHOD
    // =================================================

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("Appointment Controller POST");

        HttpSession session = req.getSession(false);

        // Login check
        if (session == null ||
            session.getAttribute("LoginPagePatientDto") == null) {

            resp.sendRedirect(
                "/HospitalManagementSystem/LoginPage.jsp"
            );

            return;
        }


        String action = req.getParameter("action");


        // =================================================
        // BOOK APPOINTMENT
        // =================================================

        if ("bookAppointment".equals(action)) {

            try {


                int doctorId = Integer.parseInt(
                    req.getParameter("doctorId")
                );


                // Appointment details

                String appointmentDate =
                    req.getParameter("appointmentDate");

                String appointmentTime =
                    req.getParameter("appointmentTime");

                String reason =
                    req.getParameter("reason");


                // Get logged-in patient

                LoginPageDto loginData =
                    (LoginPageDto) session.getAttribute(
                        "LoginPagePatientDto"
                    );


                // Login se email
                String email =
                    loginData.getEmail();


                // -----------------------------------------
                // Get patient information using email
                // -----------------------------------------

                PatientDto patient =
                    patientService.getPatientByEmail(email);


                // Patient nahi mila
                if (patient == null) {

                    req.setAttribute(
                        "message",
                        "Patient information not found."
                    );

                    req.getRequestDispatcher(
                        "/Patient/BookAppointment.jsp"
                    ).forward(req, resp);

                    return;
                }


                // Get patient ID

                int patientId =
                    patient.getPatientId();


                // -----------------------------------------
                // Create Appointment DTO
                // -----------------------------------------

                AppointmentDto appointment =
                    new AppointmentDto(
                        doctorId,
                        patientId,
                        appointmentDate,
                        appointmentTime,
                        reason
                    );


                // Book Appointment

                String result =
                    appointmentService.bookAppointment(
                        appointment
                    );


                // SUCCESS

                if (result.equals(
                        "Appointment booked successfully")) {

                    session.setAttribute(
                        "appointmentMessage",
                        result
                    );


                    // Redirect to appointment page
                    resp.sendRedirect(
                        "/HospitalManagementSystem/AppointmentController"
                    );

                    return;
                }


                // FAILURE

                req.setAttribute(
                    "message",
                    result
                );

                req.getRequestDispatcher(
                    "/Patient/BookAppointment.jsp"
                ).forward(req, resp);

                return;


            } catch (NumberFormatException e) {

                e.printStackTrace();

                req.setAttribute(
                    "message",
                    "Invalid Doctor ID."
                );

                req.getRequestDispatcher(
                    "/Patient/BookAppointment.jsp"
                ).forward(req, resp);

                return;
            }
        }
    }
}