package com.anudip.hms.dto;

public class LoginPageDto {
	
	private String email;
	private String password;
	private int adminId;
	
	 public LoginPageDto(String email,String password){
		 this.email=email;
		 this.password=password;
	
	}

	 public String getEmail() {
		 return email;
	 }

	 public void setEmail(String email) {
		 this.email = email;
	 }

	 public String getPassword() {
		 return password;
	 }

	 public void setPassword(String password) {
		 this.password = password;
	 }

	 @Override
	 public String toString() {
		return "LoginPageDto [email=" + email + ", password=" + password + "]";
	 }
	 
	 
	// Returns the Admin ID associated with this doctor.
	// Used to identify which admin created this doctor.	
	 
	 public int getAdminId() {
		 
		 return this.adminId;
	 }
	 
	 public void setAdminId(int adminId) {
		 
		  this.adminId=adminId;
	 }
	 

}
