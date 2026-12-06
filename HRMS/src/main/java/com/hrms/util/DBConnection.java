package com.hrms.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static final String url="jdbc:mysql://localhost:3306/hrms";
	public static final String username="root";
	public static final String password="";
	
	public static Connection getConnection() throws Exception
	{
		return DriverManager.getConnection(url, username, password);
	}
}
