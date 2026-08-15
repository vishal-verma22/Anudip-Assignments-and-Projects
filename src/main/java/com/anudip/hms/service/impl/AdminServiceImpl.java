package com.anudip.hms.service.impl;

import com.anudip.hms.dto.AdminDto;

import com.anudip.hms.service.AdminService;
//import com.anudip.hms.service.List;
import com.anudip.hms.dao.impl.AdminDaoImpl;

import java.util.List;

import com.anudip.hms.dao.AdminDao;

public class AdminServiceImpl implements AdminService {

	AdminDao adminDao = new AdminDaoImpl();

	// for registering doctor
	public String addDoctor(AdminDto adminDto) {

		String password = adminDto.getPassword();
		String confirmPassword = adminDto.getConfirmPassword();

		if (password.equals(confirmPassword)) {
			return adminDao.addDoctor(adminDto);

		}
		return "Password and Confirm Password do not match.";
	}

	// for SEARCHING doctor by id

	public List<AdminDto> searchDoctorByID(int Id) {

		return adminDao.searchDoctorByID(Id);

	}

	// for SEARCHING DOCTOR BY NAME
	public List<AdminDto> searchDoctorByName(String name) {
		return adminDao.searchDoctorByName(name);

	}

	public List<AdminDto> searchDoctorBySpecifiction(String specifiction) {
		return adminDao.searchDoctorBySpecifiction(specifiction);

	}

	// for getting Total Registered patient count
	public int getTotalRegisterPatientCount() {
		return adminDao.getTotalRegisterPatientCount();
	}
	// for getting Total Active patient count

	public int getTotalActivePatientCount() {

		return adminDao.getTotalActivePatientCount();

	}
	// for getting Total Doctor count

	public int getTotalDoctorCount() {
		return adminDao.getTotalDoctorCount();

	}

	// for getting doctor information by doctor id

	public AdminDto getDoctorInformationById(int doctorId) {
		return adminDao.getDoctorInformationById(doctorId);

	}
	
	@Override
	public String deleteDoctor(int doctorId) {

	    return adminDao.deleteDoctor(doctorId);
	}
	@Override
	public List<AdminDto> getAllDoctors() {

	    return adminDao.getAllDoctors();

	}@Override
	public AdminDto getAdminById(int adminId) {

	    return adminDao.getAdminById(adminId);
	}
}
