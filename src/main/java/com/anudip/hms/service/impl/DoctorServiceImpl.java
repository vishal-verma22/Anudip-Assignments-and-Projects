package com.anudip.hms.service.impl;

import com.anudip.hms.dao.DoctorDao;
import com.anudip.hms.dao.impl.DoctorDaoImpl;
import com.anudip.hms.dto.DoctorDto;
import com.anudip.hms.service.DoctorService;

public class DoctorServiceImpl implements DoctorService {

    DoctorDao doctorDao = new DoctorDaoImpl();

    @Override
    public DoctorDto getDoctorByEmail(String email) {

        return doctorDao.getDoctorByEmail(email);
    }
}