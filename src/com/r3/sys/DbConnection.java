package com.r3.sys;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	
	public static Connection connect()
	{
		Connection con = null;
		
		try{
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("Class load Successfully");
			try{
				con = DriverManager.getConnection("jdbc:mysql://localhost:3306/meddb","root","");
				System.out.println("Connection established");
			
			}catch(SQLException e){
				e.printStackTrace();
			}
			
	
	
			
		}catch(ClassNotFoundException e){
			e.getStackTrace();
		}
		
	
		return con;
		
		
	}
	
	


}