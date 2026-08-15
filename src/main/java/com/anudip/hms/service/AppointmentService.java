package com.anudip.hms.service;

import com.anudip.hms.dto.AppointmentDto;
import java.util.List;

public interface AppointmentService {

    String bookAppointment(AppointmentDto appointment);
    public List<AppointmentDto> getAppointmentsByPatientId(int patientId);
    
    // Get all appointments of a doctor
    List<AppointmentDto> getAppointmentsByDoctorId(int doctorId);

    // Get appointments of a doctor by status
    List<AppointmentDto> getAppointmentsByDoctorIdAndStatus(int doctorId, String status);

    // Update appointment status
    String updateAppointmentStatus(int appointmentId, String status);


}