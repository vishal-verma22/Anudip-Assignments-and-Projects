package com.anudip.hms.dao.impl;

import java.sql.*;

import com.anudip.hms.dao.LoginPageDao;
import com.anudip.hms.dto.LoginPageDto;
import com.anudip.hms.utility.DbConnection;

public class LoginPageDaoImpl implements LoginPageDao{

	 public  String AuthenticateUser(LoginPageDto LoginPageData) {
		 
		 	String isAuthenticate;
		 
		 try {
		 Connection con = DbConnection.getConnection();
		 String query="Select *from users where email=? AND password=?";
		 
		PreparedStatement ps= con.prepareStatement(query);
		 
		 String email=LoginPageData.getEmail();
		 String password=LoginPageData.getPassword();
		 ps.setString(1,email);
		 ps.setString(2,password);
		
		 
		 
		ResultSet rs=ps.executeQuery();
		
		if(rs.next()) {
			
			isAuthenticate=rs.getString("role");
			int userid=rs.getInt("user_id");
			
			
			// for getting admin id
			
			if(isAuthenticate.equals("Admin")){
				
				System.out.println("enter in fun");

				String query2="select Admin_id from admin where user_id=?";
				PreparedStatement ps2=con.prepareStatement(query2);
				ps2.setInt(1,userid);
				ResultSet rs2=ps2.executeQuery();

				
				if(rs2.next()) {
					
					LoginPageData.setAdminId(rs2.getInt("Admin_id"));
				}

			}
			
		}else
			isAuthenticate="Please check your Email and Password";


		 } catch(Exception e){
				isAuthenticate=e.getMessage();

			 
		 }
		 
		 
		 return isAuthenticate;

	 }
	 }

