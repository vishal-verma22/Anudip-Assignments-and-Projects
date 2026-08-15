package com.anudip.hms.dao;

import com.anudip.hms.dto.PatientDto;

public interface PatientDao {

	String addPatient(PatientDto patient);
    PatientDto getPatientByEmail(String email);


}