# 🏥 Hospital Management System

A web-based **Hospital Management System** developed using **Java, JSP, Servlets, JDBC, MySQL, HTML, CSS, and JavaScript**.

The system is designed to digitally manage essential hospital activities such as user authentication, doctor management, patient management, appointment scheduling, and medical history management through role-based access.

---

## 📌 Project Overview

The Hospital Management System provides a centralized platform for managing interactions between **Administrators, Doctors, and Patients**.

The application follows a structured **MVC-based architecture** with separate Controller, Service, DAO, and DTO layers. This makes the application easier to maintain, understand, and extend.

The system uses **MySQL** as the backend database and **Apache Tomcat** as the application server.

---

## 🎯 Objectives

The main objectives of this project are:

- Digitize basic hospital management operations.
- Provide secure role-based access to different users.
- Simplify doctor and patient management.
- Manage appointment scheduling and status.
- Maintain medical history associated with appointments.
- Reduce manual record management.
- Provide a structured and user-friendly web interface.

---

## 👥 User Roles

The application supports three major user roles:

### 👨‍💼 Admin

The Admin is responsible for managing doctors and monitoring the hospital system.

**Features:**

- Admin Login
- Admin Dashboard
- Admin Profile
- Register Doctor
- View Doctor Details
- Search Doctors
- Search by Doctor ID
- Search by Doctor Name
- Search by Specialization
- Delete Doctor
- View Patient Statistics
- View Doctor Statistics

---

### 👨‍⚕️ Doctor

Doctors can manage their appointments and maintain patient medical records.

**Features:**

- Doctor Login
- Doctor Dashboard
- View Appointments
- Confirm Appointments
- Complete Appointments
- Manage Medical History
- Add Diagnosis
- Add Prescription
- Add Treatment
- Add Doctor Notes

---

### 👤 Patient

Patients can manage their profile, doctors, appointments, and medical records.

**Features:**

- Patient Registration/Login
- Patient Profile
- View Doctors
- Book Appointment
- View Appointments
- Track Appointment Status
- View Medical History

---

## ✨ Key Features

### 🔐 Authentication

- Login system for Admin, Doctor, and Patient.
- Role-based redirection.
- Session-based user information management.

### 👨‍⚕️ Doctor Management

Admin can:

- Register new doctors.
- Store doctor qualifications and specialization.
- Manage consultation fees.
- Manage availability.
- Search doctors.
- View complete doctor information.
- Delete doctors.

### 📅 Appointment Management

The appointment module manages:

- Doctor selection
- Patient selection
- Appointment date
- Appointment time
- Appointment reason
- Appointment status

Appointment statuses include:

```text
PENDING
CONFIRMED
COMPLETED
CANCELLED


🏗️ System Architecture

The application follows an MVC-based layered architecture:

                    ┌──────────────────┐
                    │      JSP / UI    │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │    Controller    │
                    │    (Servlets)    │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │     Service      │
                    │     Layer        │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │       DAO        │
                    │      Layer       │
                    └────────┬─────────┘
                             │
                             ▼
                    ┌──────────────────┐
                    │      MySQL       │
                    │     Database     │
                    └──────────────────┘



Database Relationship
                       ┌─────────────┐
                       │    users    │
                       └──────┬──────┘
                              │
               ┌──────────────┼──────────────┐
               │              │              │
               ▼              ▼              ▼
          ┌─────────┐    ┌─────────┐    ┌─────────┐
          │  admin  │    │ doctor  │    │ patient │
          └─────────┘    └────┬────┘    └────┬────┘
                              │               │
                              │               │
                              └───────┬───────┘
                                      │
                                      ▼
                               ┌──────────────┐
                               │ appointment  │
                               └───────┬──────┘
                                       │
                                       ▼
                              ┌─────────────────┐
                              │ medical_history │
                              └─────────────────┘
