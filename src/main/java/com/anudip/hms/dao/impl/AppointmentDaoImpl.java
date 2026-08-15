package com.anudip.hms.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.anudip.hms.dao.AppointmentDao;
import com.anudip.hms.dto.AppointmentDto;
import com.anudip.hms.utility.DbConnection;

public class AppointmentDaoImpl implements AppointmentDao {

	// booking appointment
	@Override
	public String bookAppointment(AppointmentDto appointment) {

		try {

			Connection con = DbConnection.getConnection();

			String query = "INSERT INTO appointment " + "(doctor_id, patient_id, appointment_date, "
					+ "appointment_time, reason) " + "VALUES (?, ?, ?, ?, ?)";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, appointment.getDoctorId());
			ps.setInt(2, appointment.getPatientId());
			ps.setString(3, appointment.getAppointmentDate());
			ps.setString(4, appointment.getAppointmentTime());
			ps.setString(5, appointment.getReason());

			int result = ps.executeUpdate();

			if (result > 0) {
				return "Appointment booked successfully";
			}

		} catch (Exception e) {

			e.printStackTrace();
			return e.getMessage();
		}

		return "Appointment booking failed";
	}

	// view booked appointment
	@Override
	public List<AppointmentDto> getAppointmentsByPatientId(int patientId) {

	    List<AppointmentDto> appointments = new ArrayList<>();

	    try {

	        Connection con = DbConnection.getConnection();

	        String query =
	                "SELECT a.appointment_id, "
	                + "a.doctor_id, "
	                + "a.patient_id, "
	                + "a.appointment_date, "
	                + "a.appointment_time, "
	                + "a.reason, "
	                + "a.status, "
	                + "d.full_name AS doctor_name, "
	                + "d.specialization "
	                + "FROM appointment a "
	                + "JOIN doctor d ON a.doctor_id = d.doctor_id "
	                + "WHERE a.patient_id = ? "
	                + "ORDER BY a.appointment_date DESC, "
	                + "a.appointment_time DESC";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, patientId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            AppointmentDto appointment = new AppointmentDto();

	            appointment.setAppointmentId(
	                    rs.getInt("appointment_id"));

	            appointment.setDoctorId(
	                    rs.getInt("doctor_id"));

	            appointment.setPatientId(
	                    rs.getInt("patient_id"));

	            appointment.setDoctorName(
	                    rs.getString("doctor_name"));

	            appointment.setSpecialization(
	                    rs.getString("specialization"));

	            appointment.setAppointmentDate(
	                    rs.getString("appointment_date"));

	            appointment.setAppointmentTime(
	                    rs.getString("appointment_time"));

	            appointment.setReason(
	                    rs.getString("reason"));

	            appointment.setStatus(
	                    rs.getString("status"));

	            appointments.add(appointment);
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return appointments;
	}
	// =================================================
	// GET ALL APPOINTMENTS OF DOCTOR
	// =================================================

	@Override
	public List<AppointmentDto> getAppointmentsByDoctorId(int doctorId) {

		List<AppointmentDto> appointments = new ArrayList<>();

		try {

			Connection con = DbConnection.getConnection();

			String query = "SELECT a.appointment_id, " + "a.doctor_id, " + "a.patient_id, " + "a.appointment_date, "
					+ "a.appointment_time, " + "a.reason, " + "a.status, " + "p.full_name, " + "p.phone "
					+ "FROM appointment a " + "JOIN patient p ON a.patient_id = p.patient_id "
					+ "WHERE a.doctor_id = ? " + "ORDER BY a.appointment_date DESC, " + "a.appointment_time DESC";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, doctorId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				AppointmentDto appointment = new AppointmentDto();

				appointment.setAppointmentId(rs.getInt("appointment_id"));

				appointment.setDoctorId(rs.getInt("doctor_id"));

				appointment.setPatientId(rs.getInt("patient_id"));

				appointment.setAppointmentDate(rs.getString("appointment_date"));

				appointment.setAppointmentTime(rs.getString("appointment_time"));

				appointment.setReason(rs.getString("reason"));

				appointment.setStatus(rs.getString("status"));

				appointment.setPatientName(rs.getString("full_name"));

				appointment.setPatientPhone(rs.getString("phone"));

				appointments.add(appointment);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return appointments;
	}

//=================================================
//GET DOCTOR APPOINTMENTS BY STATUS
//=================================================

	@Override
	public List<AppointmentDto> getAppointmentsByDoctorIdAndStatus(int doctorId, String status) {

		List<AppointmentDto> appointments = new ArrayList<>();

		try {

			Connection con = DbConnection.getConnection();

			String query = "SELECT a.appointment_id, " + "a.doctor_id, " + "a.patient_id, " + "a.appointment_date, "
					+ "a.appointment_time, " + "a.reason, " + "a.status, " + "p.full_name, " + "p.phone "
					+ "FROM appointment a " + "JOIN patient p ON a.patient_id = p.patient_id "
					+ "WHERE a.doctor_id = ? " + "AND a.status = ? " + "ORDER BY a.appointment_date DESC, "
					+ "a.appointment_time DESC";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, doctorId);
			ps.setString(2, status);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				AppointmentDto appointment = new AppointmentDto();

				appointment.setAppointmentId(rs.getInt("appointment_id"));

				appointment.setDoctorId(rs.getInt("doctor_id"));

				appointment.setPatientId(rs.getInt("patient_id"));

				appointment.setAppointmentDate(rs.getString("appointment_date"));

				appointment.setAppointmentTime(rs.getString("appointment_time"));

				appointment.setReason(rs.getString("reason"));

				appointment.setStatus(rs.getString("status"));

			appointment.setPatientName(rs.getString("full_name"));

		appointment.setPatientPhone(rs.getString("phone"));

				appointments.add(appointment);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return appointments;
	}

//=================================================
//UPDATE APPOINTMENT STATUS
//=================================================

	@Override
	public String updateAppointmentStatus(int appointmentId, String status) {

		try {

			Connection con = DbConnection.getConnection();

			String query = "UPDATE appointment " + "SET status = ? " + "WHERE appointment_id = ?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, status);
			ps.setInt(2, appointmentId);

			int result = ps.executeUpdate();

			if (result > 0) {
				return "Appointment status updated successfully";
			}

		} catch (Exception e) {

			e.printStackTrace();
			return e.getMessage();
		}

		return "Appointment status update failed";
	}

}