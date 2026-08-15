package com.anudip.hms.service.impl;

import java.util.List;

import com.anudip.hms.dao.AppointmentDao;
import com.anudip.hms.dao.impl.AppointmentDaoImpl;
import com.anudip.hms.dto.AppointmentDto;
import com.anudip.hms.service.AppointmentService;

public class AppointmentServiceImpl implements AppointmentService {

    AppointmentDao appointmentDao = new AppointmentDaoImpl();

    @Override
    public String bookAppointment(AppointmentDto appointment) {

        return appointmentDao.bookAppointment(appointment);
    }
    @Override
    public List<AppointmentDto> getAppointmentsByPatientId(int patientId) {

        return appointmentDao.getAppointmentsByPatientId(patientId);
    }
    
    @Override
    public List<AppointmentDto> getAppointmentsByDoctorId(int doctorId) {

        return appointmentDao.getAppointmentsByDoctorId(doctorId);
    }

    @Override
    public List<AppointmentDto> getAppointmentsByDoctorIdAndStatus(
            int doctorId, String status) {

        return appointmentDao.getAppointmentsByDoctorIdAndStatus(
                doctorId, status);
    }

    @Override
    public String updateAppointmentStatus(
            int appointmentId, String status) {

        return appointmentDao.updateAppointmentStatus(
                appointmentId, status);
    }
}