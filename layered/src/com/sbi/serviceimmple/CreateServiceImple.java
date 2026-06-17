package com.sbi.serviceimmple;

import java.lang.foreign.AddressLayout;
import java.util.Scanner;

import com.sbi.entity.Address;
import com.sbi.entity.Employee;
import com.sbi.service.CreateService;

public class CreateServiceImple implements CreateService{

	Employee e1=new Employee();
	Address a1=new Address();	
	@Override
	public void addEmployee() {
		
		Scanner s1 = new Scanner(System.in);
		
		System.out.println("Enter ID:");
		e1.setId(s1.nextInt());
		
		System.out.println("Enter Name: ");
		e1.setName(s1.next());
		
		System.out.println("Enter dept:");
		e1.setDept(s1.next());
		
		System.out.println("Enter salary:");
		e1.setSalary(s1.nextInt());
		
		System.out.println("Enter the Address Details");
		
		System.out.println("Enter FlatNo.: ");
		a1.setFlatno(s1.nextInt());
		
		System.out.println("Enter area: ");
		a1.setArea(s1.next());
		
		System.out.println("Enter city :");
		a1.setCity(s1.next());
		
		System.out.println("Enter PINCode: ");
		a1.setPincode(s1.nextInt());
		
		e1.setAddress(a1);
		
		
		
		
	}

}
