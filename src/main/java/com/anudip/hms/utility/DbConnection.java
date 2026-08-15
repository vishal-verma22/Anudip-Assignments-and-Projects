package com.anudip.hms.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

	private static Connection con;

	public static Connection getConnection() {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/hospital_management_system",
					"root",
					"YOUR_PASSWORD"
					);

		} catch(Exception e) {

			e.printStackTrace();

		}

		return con;
	}

}
