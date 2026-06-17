package com.amazon.login;

import java.util.Scanner;

public class StudentBusiness {
	Student s1=new Student();
	
	public void getData() {
		Scanner s2=new Scanner(System.in);
		System.out.println("Enter the Student ID:");
		int id=s2.nextInt();
		s1.setId(id);
	}
	
	public void displayData() {
		System.out.println("Student id id :"+s1.getId());
		
	}
}
