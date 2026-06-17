package com.amazon.login;

import java.util.Scanner;

public class TeacherBusiness {
	
	Teacher t1=new Teacher();
	
	public void getData() {
		Scanner s3=new Scanner(System.in);
		System.out.println("Enter the Teacher ID:");
		int id=s3.nextInt();
		t1.setId(id);
	}
	
	public void displayData() {
		System.out.println("Teacher id :"+t1.getId());
		
	}


}
