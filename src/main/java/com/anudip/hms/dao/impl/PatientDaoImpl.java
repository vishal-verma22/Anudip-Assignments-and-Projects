package com.anudip.hms.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.anudip.hms.dao.PatientDao;
import com.anudip.hms.dto.PatientDto;
import com.anudip.hms.utility.DbConnection;

public class PatientDaoImpl implements PatientDao {

	@Override
	public String addPatient(PatientDto patient) {

		String isAdded = "";

		try {

			Connection con = DbConnection.getConnection();

			// Inserting detail in User table

			// for patient assigning default role 
			String role = "patient";

			String query1 = "insert into users(email,password,role) values(?,?,?)";
			PreparedStatement ps1 = con.prepareStatement(query1, Statement.RETURN_GENERATED_KEYS);
			ps1.setString(1, patient.getEmailAddress());
			ps1.setString(2, patient.getPassword());
			ps1.setString(3, role);

			int result1 = ps1.executeUpdate();
			ResultSet rs = ps1.getGeneratedKeys();

			if (result1 <= 0) {
				return isAdded = "Registration Failed";

			}

			int Userid = 0;

			// for getting user_id generated in user table
			if (rs.next()) {
				Userid = rs.getInt(1);

			}

			// Inserting detail in Patient table
			String query2 = "insert into patient(full_name,phone,gender, date_of_birth,user_id) values(?,?,?,?,?)";

			PreparedStatement ps2 = con.prepareStatement(query2);

			ps2.setString(1, patient.getFullName());
			ps2.setString(2, patient.getPhoneNo());
			ps2.setString(3, patient.getGender());
			ps2.setString(4, patient.getDob());
			ps2.setInt(5, Userid);

			int result2 = ps2.executeUpdate();

			if (result2 > 0) {

				isAdded = "success";

			}

		} catch (Exception e) {

			e.printStackTrace();

			isAdded = e.getMessage();

		}

		return isAdded;
	}
	@Override
	public PatientDto getPatientByEmail(String email) {

	    PatientDto patient = null;

	    try {

	        Connection con = DbConnection.getConnection();

	        String query =
	                "SELECT p.patient_id, p.full_name, p.gender, " +
	                "p.phone, p.date_of_birth, p.user_id " +
	                "FROM patient p " +
	                "JOIN users u ON p.user_id = u.user_id " +
	                "WHERE u.email = ?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            patient = new PatientDto();

	            patient.setPatientId(
	                    rs.getInt("patient_id")
	            );

	            patient.setFullName(
	                    rs.getString("full_name")
	            );

	            patient.setGender(
	                    rs.getString("gender")
	            );

	            patient.setPhoneNo(
	                    rs.getString("phone")
	            );

	            patient.setDob(
	                    rs.getString("date_of_birth")
	            );

	          
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return patient;
	}

}