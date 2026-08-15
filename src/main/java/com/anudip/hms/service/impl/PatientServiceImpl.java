package com.anudip.hms.service.impl;

import com.anudip.hms.dao.PatientDao;
import com.anudip.hms.dao.impl.PatientDaoImpl;
import com.anudip.hms.dto.PatientDto;
import com.anudip.hms.service.PatientService;

public class PatientServiceImpl implements PatientService {

	PatientDao patientDao = new PatientDaoImpl();

	@Override
	public String addPatient(PatientDto patient) {

		
		String password=patient.getPassword();
		String confirmPassword=patient.getConfirmPassword();
		
		
		if(password.equals(confirmPassword)) {
			
			return patientDao.addPatient(patient);

		}else {
		
			return "password did not matched";
			
		}

	}
	
	@Override
	public PatientDto getPatientByEmail(String email) {

	    return patientDao.getPatientByEmail(email);
	}

}