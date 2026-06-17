package com.flipkart.rivision;

import java.util.Scanner;

public class Business extends GrandChild{
	 
	Scanner s1=new Scanner(System.in);
	
	@Override
	void getData() {
		
		System.out.println("Enter id: ");
		setId((s1.nextInt()));
		
		System.out.println("Enter name : ");
		setName(s1.next());
		
		System.out.println("Enter age: ");
		setAge(s1.nextInt());
		
		System.out.println("Enter city: ");
		setCity(s1.next());
		
		System.out.println("Enter Salary: ");
		setAdharNo(s1.nextInt());
		
		System.out.println("Enter Adhar No.: ");
		setAdharNo(s1.nextInt());
		
	}

	@Override
	void displayData() {
		
		System.out.println("Id is: "+getId());
		System.out.println("Name is: "+getName());
		System.out.println("Age is: "+getAge());
		System.out.println("City is: "+getCity());
		System.out.println("Salary is: "+getSalary());
		System.out.println("adhar No. is: "+getAdharNo());
		
	}

}
