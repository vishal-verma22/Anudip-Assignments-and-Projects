package com.anudip.hms.service;

import com.anudip.hms.dto.DoctorDto;

public interface DoctorService {

    DoctorDto getDoctorByEmail(String email);

}