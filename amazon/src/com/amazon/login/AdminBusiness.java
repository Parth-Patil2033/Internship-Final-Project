package com.amazon.login;

import java.util.Scanner;

public class AdminBusiness {
	
	Admin a1=new Admin();
	
	public void getData() {
		Scanner s3=new Scanner(System.in);
		System.out.println("Enter the Admin ID:");
		int id=s3.nextInt();
		a1.setId(id);
	}
	
	public void displayData() {
		System.out.println("Admin id :"+a1.getId());
		
	}

}
