package com.anudip.hms.dto;

public class PatientDto {

	private int patientId;
	private String fullName;
	private String emailAddress;
	private String phoneNo;
	private String gender;
	private String dob;
	private String password;
	private String confirmPassword;

	// Parameterized Constructor
	public PatientDto(int patientId, String fullName, String emailAddress,
			String phoneNo, String gender, String dob,
			String password, String confirmPassword) {

		this.patientId = patientId;
		this.fullName = fullName;
		this.emailAddress = emailAddress;
		this.phoneNo = phoneNo;
		this.gender = gender;
		this.dob = dob;
		this.password = password;
		this.confirmPassword = confirmPassword;
	}

	// Parameterized Constructor
	public PatientDto(String fullName, String emailAddress,
			String phoneNo, String gender, String dob,
			String password, String confirmPassword) {

		this.fullName = fullName;
		this.emailAddress = emailAddress;
		this.phoneNo = phoneNo;
		this.gender = gender;
		this.dob = dob;
		this.password = password;
		this.confirmPassword = confirmPassword;
	}

	// Default Constructor
	public PatientDto() {
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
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

	@Override
	public String toString() {
		return "PatientDto [patientId=" + patientId + ", fullName=" + fullName
				+ ", emailAddress=" + emailAddress + ", phoneNo=" + phoneNo
				+ ", gender=" + gender + ", dob=" + dob + "]";
	}
}