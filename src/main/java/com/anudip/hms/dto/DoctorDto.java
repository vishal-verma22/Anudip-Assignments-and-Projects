package com.anudip.hms.dto;

public class DoctorDto {

    private int doctorId;
    private String doctorName;
    private String email;
    private String phone;
    private String specialization;
    private String qualification;
    private String medicalRegNo;
    private int experience;
    private String availableTiming;
    private String availableDays;
    private double fees;
    private int createdByAdminId;

    public DoctorDto() {
    }

    public int getCreatedByAdminId() {
		return createdByAdminId;
	}

	public void setCreatedByAdminId(int createdByAdminId) {
		this.createdByAdminId = createdByAdminId;
	}

	public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getMedicalRegNo() {
        return medicalRegNo;
    }

    public void setMedicalRegNo(String medicalRegNo) {
        this.medicalRegNo = medicalRegNo;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getAvailableTiming() {
        return availableTiming;
    }

    public void setAvailableTiming(String availableTiming) {
        this.availableTiming = availableTiming;
    }

    public String getAvailableDays() {
        return availableDays;
    }

    public void setAvailableDays(String availableDays) {
        this.availableDays = availableDays;
    }

    public double getFees() {
        return fees;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }
}