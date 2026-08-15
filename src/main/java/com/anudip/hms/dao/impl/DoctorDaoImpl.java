package com.anudip.hms.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.anudip.hms.dao.DoctorDao;
import com.anudip.hms.dto.DoctorDto;
import com.anudip.hms.utility.DbConnection;

public class DoctorDaoImpl implements DoctorDao {

	@Override
    public DoctorDto getDoctorByEmail(String email) {

        DoctorDto doctor = null;

        try {

            Connection con = DbConnection.getConnection();

            String query =
                    "SELECT d.doctor_id, d.full_name, d.specialization, " +
                    "d.qualification, d.experience, d.consultation_fee, " +
                    "d.available_days, d.available_time, d.phone, " +
                    "d.registration_no, d.created_by, u.email " +
                    "FROM doctor d " +
                    "JOIN users u ON d.user_id = u.user_id " +
                    "WHERE u.email = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                doctor = new DoctorDto();

                doctor.setDoctorId(
                        rs.getInt("doctor_id"));

                doctor.setDoctorName(
                        rs.getString("full_name"));

                doctor.setEmail(
                        rs.getString("email"));

                doctor.setSpecialization(
                        rs.getString("specialization"));

                doctor.setQualification(
                        rs.getString("qualification"));

                doctor.setExperience(
                        rs.getInt("experience"));

                doctor.setFees(
                        rs.getDouble("consultation_fee"));

                doctor.setAvailableDays(
                        rs.getString("available_days"));

                doctor.setAvailableTiming(
                        rs.getString("available_time"));

                doctor.setPhone(rs.getString("phone"));

                doctor.setMedicalRegNo(
                        rs.getString("registration_no"));

                doctor.setCreatedByAdminId(rs.getInt("created_by"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return doctor;
    }
}