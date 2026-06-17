package com.sbi.loan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//try with resource.
//It used for allocation and deallocation.
//No need to use finally Block.
//It is used only for developer.

public class Test {
	
	public static void main(String[] args) throws SQLException {
		
		try(Connection connection=DriverManager.getConnection("","","");)
		{
			
		}
	}
}
