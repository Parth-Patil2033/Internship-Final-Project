package com.sbi.contacts;    // these class is hiding complex data. so it is abstraction in java.

public class EmployeeTest {
        
	public static void main(String[] args) {
		EmployeeBusiness e1= new EmployeeBusiness();
		e1.getData();
		e1.displayData();
	}
}
