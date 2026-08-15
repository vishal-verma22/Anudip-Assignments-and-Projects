package com.anudip.hms.dao;

import com.anudip.hms.dto.AdminDto;
import java.util.List;

public interface AdminDao {

	// for Registering doctor
	public String addDoctor(AdminDto adminDto);

	// Search Doctor by id
		public List<AdminDto> searchDoctorByID(int Id);
		// Search Doctor by name

		public List<AdminDto>  searchDoctorByName(String name);
		// Search Doctor by specifiction

		public List<AdminDto>  searchDoctorBySpecifiction(String specifiction);
		
		
		// for getting Total Registered patient count
		public int getTotalRegisterPatientCount();
		// for getting Total Active patient count

		public int getTotalActivePatientCount();
		// for getting Total  Doctor count

		public int getTotalDoctorCount();
		
		// for getting doctor information by doctor id
		public AdminDto getDoctorInformationById(int doctorId);
		
		// delete doctor by doctor id
		public String deleteDoctor(int doctorId);
		
		
		public List<AdminDto> getAllDoctors();
		
		public AdminDto getAdminById(int adminId);	}


