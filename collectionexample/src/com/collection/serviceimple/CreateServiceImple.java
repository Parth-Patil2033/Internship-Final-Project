package com.collection.serviceimple;

import java.lang.foreign.AddressLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.collection.entity.Address;
import com.collection.entity.Student;
import com.collection.service.CreateService;

public class CreateServiceImple implements CreateService{
	
	Student s1=new Student();
	Address a1=new Address();
	@Override
	public void addStudent() {
		
		List<Student> l1 = new ArrayList<Student>();
		 
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student Name: ");
		s1.setName(sc.next());
		
		System.out.println("Enter Roll No.: ");
		s1.setRollno(sc.nextInt());
		
		System.out.println("Enter Percentage: ");
		s1.setPer(sc.nextFloat());
		
		System.out.println("Enter Department: ");
		s1.setDept(sc.next());
		
		System.out.println("Enter Your Address Details Here");
		
		System.out.println("Enter Flat No.: ");
		a1.setFlatno(sc.nextInt());
		
		System.out.println("Enter Area: ");
		a1.setArea(sc.next());
		
		System.out.println("Enter City: ");
		a1.setCity(sc.next());
		
		System.out.println("Enter Pin Code: ");
		a1.setPincode(sc.nextInt());
		
		System.out.println("Enter State: ");
		a1.setState(sc.next());
		
		System.out.println("Enter Country: ");
		a1.setCountry(sc.next());
		
		s1.setAddress(a1);
		l1.add(s1);
		System.out.println(l1);
	}

}
