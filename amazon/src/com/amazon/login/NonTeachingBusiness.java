package com.amazon.login;

import java.util.Scanner;

public class NonTeachingBusiness {
	NonTeaching n1=new NonTeaching();
	
	public void getData() {
		Scanner s3=new Scanner(System.in);
		System.out.println("Enter the NonTeaching ID:");
		int id=s3.nextInt();
		n1.setId(id);
	}
	
	public void displayData() {
		System.out.println("NonTeaching id :"+n1.getId());
		
	}

}
