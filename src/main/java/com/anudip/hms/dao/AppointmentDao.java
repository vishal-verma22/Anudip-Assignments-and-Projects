package com.anudip.hms.dao;

import com.anudip.hms.dto.AppointmentDto;
import java.util.List;

public interface AppointmentDao {

    String bookAppointment(AppointmentDto appointment);
    public List<AppointmentDto> getAppointmentsByPatientId(int patientId);
    
 // Get all appointments of a doctor
    List<AppointmentDto> getAppointmentsByDoctorId(int doctorId);

    // Get appointments of a doctor by status
    List<AppointmentDto> getAppointmentsByDoctorIdAndStatus(int doctorId, String status);

    // Update appointment status
    String updateAppointmentStatus(int appointmentId, String status);

}