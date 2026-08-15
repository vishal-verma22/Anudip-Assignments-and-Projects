package com.anudip.hms.dto;

import org.apache.catalina.util.ToStringUtil;

public class AdminDto {

	private String drName;
	private String drEmail;
	private String password;
	private String confirmPassword;
	private String drContact;

	private String specialization;
	private String qualification;
	private String medicalRegNo;
	private int experience;

	private String availableTiming;
	private String availableDays;

	private double fees;
	private int adminId;
	private int doctorId;
	private String adminName;
	private String adminEmail;
	private String adminPhone;

    // Default Constructor (Required for Search)
    public AdminDto() {

    }
	
	public AdminDto(String drName, String drEmail, String password, String confirmPassword, String drContact,
			String specialization, String qualification, int experience, String availableTiming, String availableDays,
			double fees,String medicalRegNo) {

		this.drName = drName;
		this.drEmail = drEmail;
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.drContact = drContact;
		this.specialization = specialization;
		this.qualification = qualification;
		this.experience = experience;
		this.availableTiming = availableTiming;
		this.availableDays = availableDays;
		this.fees = fees;
		this.medicalRegNo=medicalRegNo;
	}

	public String getDrName() {
		return drName;
	}

	public void setDrName(String drName) {
		this.drName = drName;
	}

	public String getDrEmail() {
		return drEmail;
	}

	public void setDrEmail(String drEmail) {
		this.drEmail = drEmail;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public String getDrContact() {
		return drContact;
	}

	public void setDrContact(String drContact) {
		this.drContact = drContact;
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
	public String getMedicalRegNo() {
		return this.medicalRegNo;
	}

	public void setMedicalRegNo(String medicalRegNo) {
		this.medicalRegNo=medicalRegNo;
	}

	
	// To store the logged-in Admin ID

	public int getAdminId() {
	    return adminId;
	}

	public void setAdminId(int adminId) {
	    this.adminId = adminId;
	}
	
	public int getDoctorId() {
		return doctorId;
	}
	
	
	public void setDoctorId(int doctorId) {
		this.doctorId=doctorId;
	}
	public String getAdminName() {
	    return adminName;
	}

	public void setAdminName(String adminName) {
	    this.adminName = adminName;
	}

	public String getAdminEmail() {
	    return adminEmail;
	}

	public void setAdminEmail(String adminEmail) {
	    this.adminEmail = adminEmail;
	}

	public String getAdminPhone() {
	    return adminPhone;
	}

	public void setAdminPhone(String adminPhone) {
	    this.adminPhone = adminPhone;
	}
	
	
	@Override
	public String toString() {
		return "AdminDto [drName=" + drName + ", drEmail=" + drEmail + ", password=" + password + ", confirmPassword="
				+ confirmPassword + ", drContact=" + drContact + ", specialization=" + specialization
				+ ", qualification=" + qualification + ", medicalRegNo=" + medicalRegNo + ", experience=" + experience
				+ ", availableTiming=" + availableTiming + ", availableDays=" + availableDays + ", fees=" + fees
				+ ", toString()=" + super.toString() + "]";
	}


	 
}
