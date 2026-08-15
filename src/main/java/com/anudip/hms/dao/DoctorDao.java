package com.anudip.hms.dao;

import com.anudip.hms.dto.DoctorDto;

public interface DoctorDao {

    DoctorDto getDoctorByEmail(String email);

}