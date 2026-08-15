package com.anudip.hms.service;
import com.anudip.hms.dto.LoginPageDto;

public interface LoginPageService {
	
	// method to authenticate user when he try to login
	
	String AuthenticateUser(LoginPageDto LoginPageData);

}
