package com.anudip.hms.service;

import com.anudip.hms.dto.PatientDto;

public interface PatientService {

	String addPatient(PatientDto patient);

    PatientDto getPatientByEmail(String email);

}
