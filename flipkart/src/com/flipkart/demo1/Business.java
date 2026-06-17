package com.flipkart.demo1;

import java.util.Scanner;

public class Business extends GrandChild{
	Scanner s1 = new Scanner(System.in);
	
	void getData() {
		
	System.out.println("Enter Id:");
	setId(s1.nextInt());
	
	System.out.println("Enter Name:");
	setName(s1.next());
	
	
	System.out.println("Enter city:");
	setCity(s1.next());
	
	System.out.println("Enter dept:");
	setDept(s1.next());
	
	
	System.out.println("Enter Salary:");
	setSalary(s1.nextInt());
	
	System.out.println("Enter Adhar:");
	setAdhar(s1.nextInt());
			
	}
	
  void displayData() {
	  
	  System.out.println("Id is:"+getId());
	  System.out.println("Name is:"+getName());
	  System.out.println("City is:"+getCity());
	  System.out.println("Dept is:"+getDept());
	  System.out.println("Salary is:"+getSalary());
	  System.err.println("Adhar is:"+getAdhar());
	  
  }

	
	

}
