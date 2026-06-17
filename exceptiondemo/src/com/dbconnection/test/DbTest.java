package com.dbconnection.test;

import java.sql.SQLException;

public class DbTest {
	final static String user="root";
	final static String password="Parth@2005";
	final static String url="jdbc:mysql://localhost:3306/satara";
	public static void main(String[] args)throws SQLException{
		Connection connection=DriverManager.getConnection(url,user,password);
		try {
			System.out.println("connection open ready for crud operation");
			String string="satara";
			System.out.println(string.charAt(0));
			System.out.println("db operation completed");
		}
		
		catch (Exception e) {
			System.out.println("error in code");
		}
		finally {
			connection.close();
			System.out.println("Dtabase connection close");
			
		}
	}
}
