package com.anudip.hms.service.impl;

import com.anudip.hms.dto.LoginPageDto;
import com.anudip.hms.service.LoginPageService;
import com.anudip.hms.dao.LoginPageDao;
import com.anudip.hms.dao.impl.LoginPageDaoImpl;



public class LoginPageServiceImpl implements LoginPageService{

	LoginPageDao  LoginPageDao=new LoginPageDaoImpl();
	public String AuthenticateUser(LoginPageDto LoginPageData) {
			
		return LoginPageDao.AuthenticateUser(LoginPageData);
		
	}

}
