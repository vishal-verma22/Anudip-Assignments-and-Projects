package com.anudip.hms.dao.impl;

import com.anudip.hms.dto.AdminDto;

import java.util.ArrayList;
import java.util.List;

import com.anudip.hms.dao.AdminDao;
import com.anudip.hms.utility.DbConnection;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDaoImpl implements AdminDao {

	public String addDoctor(AdminDto adminDto) {
		String role = "doctor";
		int id = 0;
		try {

			Connection con = DbConnection.getConnection();

			// for inserting patient information in users table

			String query1 = "insert into users(email,password,role) values(?,?,?)";
			PreparedStatement ps1 = con.prepareStatement(query1, Statement.RETURN_GENERATED_KEYS);
			ps1.setString(1, adminDto.getDrEmail());
			ps1.setString(2, adminDto.getPassword());
			ps1.setString(3, role);

			int result1 = ps1.executeUpdate();

			ResultSet rs = ps1.getGeneratedKeys();

			if (result1 <= 0) {

				return "Registration Failed in user table";
			}

			if (rs.next()) {

				id = rs.getInt(1);
			}

			// for inserting patient information in patient table
			String query2 = "insert into doctor(" + "full_name,specialization,qualification,experience,"
					+ "consultation_fee,available_days,available_time,phone,"
					+ "registration_no,user_id,created_by) values(?,?,?,?,?,?,?,?,?,?,?)";

			PreparedStatement ps2 = con.prepareStatement(query2);
			ps2.setString(1, adminDto.getDrName());
			ps2.setString(2, adminDto.getSpecialization());
			ps2.setString(3, adminDto.getQualification());
			ps2.setInt(4, adminDto.getExperience());
			ps2.setDouble(5, adminDto.getFees());
			ps2.setString(6, adminDto.getAvailableDays());
			ps2.setString(7, adminDto.getAvailableTiming());
			ps2.setString(8, adminDto.getDrContact());
			ps2.setString(9, adminDto.getMedicalRegNo());
			ps2.setInt(10, id);
			ps2.setInt(11, adminDto.getAdminId());

			int result2 = ps2.executeUpdate();

			if (result2 > 0) {

				return "Doctor Added Sucessfully";
			}

		} catch (Exception e) {

			e.printStackTrace();
			return e.getMessage();

		}
		return "Registration failed";
	}

	
	@Override
	public AdminDto getAdminById(int adminId) {

	    AdminDto admin = null;

	    String sql = "SELECT a.Admin_id, a.full_name, a.phone, "
	               + "u.email "
	               + "FROM admin a "
	               + "JOIN users u ON a.user_id = u.user_id "
	               + "WHERE a.Admin_id = ?";

	    try (
	        Connection con = DbConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql)
	    ) {

	        ps.setInt(1, adminId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            admin = new AdminDto();

	            admin.setAdminId(rs.getInt("Admin_id"));
	            admin.setAdminName(rs.getString("full_name"));
	            admin.setAdminPhone(rs.getString("phone"));
	            admin.setAdminEmail(rs.getString("email"));

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return admin;
	}
	
// search doctor by doctor id

	public List<AdminDto> searchDoctorByID(int Id) {

		List<AdminDto> resultSet = new ArrayList<>();

		try {
			Connection con = DbConnection.getConnection();

			String query = "select *from doctor where doctor_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, Id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {

				AdminDto doctor = new AdminDto();

				doctor.setDrName(rs.getString("full_name"));
				doctor.setSpecialization(rs.getString("specialization"));
				doctor.setQualification(rs.getString("qualification"));
				doctor.setExperience(rs.getInt("experience"));
				doctor.setFees(rs.getDouble("consultation_fee"));
				doctor.setAvailableDays(rs.getString("available_days"));
				doctor.setAvailableTiming(rs.getString("available_time"));
				doctor.setDrContact(rs.getString("phone"));
				doctor.setMedicalRegNo(rs.getString("registration_no"));
				doctor.setAdminId(rs.getInt("created_by"));
				doctor.setDoctorId(Id);

				resultSet.add(doctor);

			}

		} catch (Exception e) {

		}
		return resultSet;

	}

	// search doctor by doctor name

	public List<AdminDto> searchDoctorByName(String name) {
		List<AdminDto> resultSet = new ArrayList<>();
		try {
			Connection con = DbConnection.getConnection();
			String Query = "select *from doctor where full_name=?";
			PreparedStatement ps = con.prepareStatement(Query);
			ps.setString(1, name);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				AdminDto doctor = new AdminDto();

				doctor.setDrName(rs.getString("full_name"));
				doctor.setSpecialization(rs.getString("specialization"));
				doctor.setQualification(rs.getString("qualification"));
				doctor.setExperience(rs.getInt("experience"));
				doctor.setFees(rs.getDouble("consultation_fee"));
				doctor.setAvailableDays(rs.getString("available_days"));
				doctor.setAvailableTiming(rs.getString("available_time"));
				doctor.setDrContact(rs.getString("phone"));
				doctor.setMedicalRegNo(rs.getString("registration_no"));
				doctor.setAdminId(rs.getInt("created_by"));
				doctor.setDoctorId(rs.getInt("doctor_id"));

				resultSet.add(doctor);
			}

		} catch (Exception e) {

		}
		return resultSet;

	}

	// search doctor by doctor specfication

	public List<AdminDto> searchDoctorBySpecifiction(String specifiction) {
		List<AdminDto> resultSet = new ArrayList<>();
		try {
			Connection con = DbConnection.getConnection();
			String Query = "select *from doctor where specialization=?";
			PreparedStatement ps = con.prepareStatement(Query);
			ps.setString(1, specifiction);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				AdminDto doctor = new AdminDto();

				doctor.setDrName(rs.getString("full_name"));
				doctor.setSpecialization(rs.getString("specialization"));
				doctor.setQualification(rs.getString("qualification"));
				doctor.setExperience(rs.getInt("experience"));
				doctor.setFees(rs.getDouble("consultation_fee"));
				doctor.setAvailableDays(rs.getString("available_days"));
				doctor.setAvailableTiming(rs.getString("available_time"));
				doctor.setDrContact(rs.getString("phone"));
				doctor.setMedicalRegNo(rs.getString("registration_no"));
				doctor.setAdminId(rs.getInt("created_by"));
				doctor.setDoctorId(rs.getInt("doctor_id"));

				resultSet.add(doctor);
			}
		} catch (Exception e) {
		}
		return resultSet;
	}

	// for getting Total Registered patient count
	public int getTotalRegisterPatientCount() {
		int totalRegisterPatient = 0;

		try {
			Connection con = DbConnection.getConnection();

			// Getting total count 
			String query = "SELECT COUNT(*) FROM patient";

			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				// Storing resultSet value into int varaiable 
				totalRegisterPatient = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return totalRegisterPatient;
	}
	// ================================================
	// GET TOTAL ACTIVE PATIENT COUNT
	// ================================================

	@Override
	public int getTotalActivePatientCount() {

	    int totalActivePatient = 0;

	    try {

	        Connection con = DbConnection.getConnection();

	        String query =
	                "SELECT COUNT(*) " +
	                "FROM patient p " +
	                "JOIN users u ON p.user_id = u.user_id " +
	                "WHERE u.role = 'patient' " +
	                "AND u.status = 'Active'";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            totalActivePatient = rs.getInt(1);

	        }

	        System.out.println(
	                "Total Active Patient Count = " + totalActivePatient
	        );

	    } catch (Exception e) {

	        e.printStackTrace();

	    }

	    return totalActivePatient;
	}
	
	
	// for getting Total Doctor count

	public int getTotalDoctorCount() {
		int totalDoctor = 0;

		try {
			Connection con = DbConnection.getConnection();

			// Getting total count 
			String query = "SELECT COUNT(*) FROM doctor";

			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				// Storing resultSet value into int varaiable 
				totalDoctor = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return totalDoctor;
	}
	
	
	// for getting doctor information by doctor id

	public AdminDto getDoctorInformationById(int doctorId) {

		AdminDto doctor = new AdminDto();

		try {

			Connection con = DbConnection.getConnection();

			String query = "select *from doctor where doctor_id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, doctorId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {


				doctor.setDrName(rs.getString("full_name"));
				doctor.setSpecialization(rs.getString("specialization"));
				doctor.setQualification(rs.getString("qualification"));
				doctor.setExperience(rs.getInt("experience"));
				doctor.setFees(rs.getDouble("consultation_fee"));
				doctor.setAvailableDays(rs.getString("available_days"));
				doctor.setAvailableTiming(rs.getString("available_time"));
				doctor.setDrContact(rs.getString("phone"));
				doctor.setMedicalRegNo(rs.getString("registration_no"));
				doctor.setAdminId(rs.getInt("created_by"));
				doctor.setDoctorId(doctorId);


			}

		} catch (Exception e) {

		}
		return doctor;

	}
	
	// Delete doctor by doctor ID
	@Override
	public String deleteDoctor(int doctorId) {

	    try {

	        Connection con = DbConnection.getConnection();

	        String query = "DELETE FROM doctor WHERE doctor_id=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, doctorId);

	        int result = ps.executeUpdate();

	        if (result > 0) {
	            return "Doctor Deleted Successfully";
	        } else {
	            return "Doctor Not Found";
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	        return e.getMessage();
	    }
	}
	
	@Override
	public List<AdminDto> getAllDoctors() {

	    List<AdminDto> doctors = new ArrayList<>();

	    try {

	        Connection con = DbConnection.getConnection();

	        String query = "SELECT * FROM doctor";

	        PreparedStatement ps = con.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            AdminDto doctor = new AdminDto();

	            doctor.setDoctorId(
	                rs.getInt("doctor_id")
	            );

	            doctor.setDrName(
	                rs.getString("full_name")
	            );

	            doctor.setSpecialization(
	                rs.getString("specialization")
	            );

	            doctor.setQualification(
	                rs.getString("qualification")
	            );

	            doctor.setExperience(
	                rs.getInt("experience")
	            );

	            doctor.setFees(
	                rs.getDouble("consultation_fee")
	            );

	            doctor.setAvailableDays(
	                rs.getString("available_days")
	            );

	            doctor.setAvailableTiming(
	                rs.getString("available_time")
	            );

	            doctor.setDrContact(
	                rs.getString("phone")
	            );

	            doctor.setMedicalRegNo(
	                rs.getString("registration_no")
	            );

	            doctor.setAdminId(
	                rs.getInt("created_by")
	            );

	            doctors.add(doctor);
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return doctors;
	}

}
