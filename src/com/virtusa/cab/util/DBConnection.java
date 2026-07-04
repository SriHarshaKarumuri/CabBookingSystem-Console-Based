package com.virtusa.cab.util;

import java.sql.Connection;

import java.sql.DriverManager;

public class DBConnection {
	
	private DBConnection() {
		
	}
	
	public static Connection getConnection()
	{ 
	
	try
	{

	
	return DriverManager.getConnection("jdbc:mysql://localhost:3306/cab","root","harsha123");
	}
	
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
	
	}
}



