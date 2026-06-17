package com.sbi.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Demo {
	final static String user="root";
	final static String url="jdbc:mysql://localhost:3306/satara";
	final static String pass="Parth@2005";
	
	public static void main(String[] args) throws SQLException {
		String insert="insert into Employee values(101,'Parth','karad')";
		try(Connection connection=DriverManager.getConnection(url,user,pass);)
		{
			System.out.println("Connection sucessfully done");
			Statement statement=connection.createStatement();
			statement.executeUpdate(insert);
			System.out.println("Data Inserted Sucessfully");
			
		}
	}
}
