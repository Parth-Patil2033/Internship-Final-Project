package com.flipkart.register;

import java.util.Scanner;

public class StudentChild extends Parent {

	Student s1=new Student();
	
	void getData() {
		Scanner s2=new Scanner(System.in);
		System.out.println("Enter the Student ID:");
		s1.setId(s2.nextInt());
		
		System.out.println("Enter the Name:");
		s1.setName(s2.next());
		
		System.out.println("Enter the City:");
		s1.setCity(s2.next());
		
		System.out.println("Enter the dept");
		s1.setDept(s2.next());
		
	}
	
	void displayData() {
		
		System.out.println("student id is: "+s1.getId());
		System.out.println("name is: "+s1.getName());
		System.out.println("city is: "+s1.getCity());
		System.out.println("dept is: "+s1.getDept());
	}
	

}
