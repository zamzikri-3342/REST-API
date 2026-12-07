package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	static final String url = "jdbc:mysql://localhost:3306/hr_practice";
	static final String username = "root";
	static final String password = "root";

	
	static {
		try {
			//1. Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			System.out.println("MySQL driver not found in WEB-INF/lib");
		}
	}
	
	public static Connection getConnection() throws SQLException {
		return	DriverManager.getConnection(url, username, password);
	}
}
