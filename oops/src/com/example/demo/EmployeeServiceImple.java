package com.example.demo;

import java.util.Scanner;

public class EmployeeServiceImple implements EmployeeService {
	
	Employee e1=new Employee();
	Address a1=new Address();
	Org o1=new Org();
	
	@Override
	public void addEmployee() {
		// TODO Auto-generated method stub
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter ID: ");
		int id=s1.nextInt();
		System.out.println("Enter Name: ");
		String name=s1.next();
		System.out.println("Enter Dept: ");
		String dept=s1.next();
		System.out.println("Enter Salary: ");
		int salary=s1.nextInt();
		
		System.out.println("Enter Address Details");
		System.out.println("Enter FlatNo.: ");
		int flatno=s1.nextInt();
		System.out.println("Enter Area: ");
		String areaString=s1.next();
		System.out.println("Enter city: ");
		String city=s1.next();
		System.out.println("Enter Pin Code: ");
		int pincode=s1.nextInt();
		
		System.out.println("Enter RegNo.: ");
		int regno=s1.nextInt();
		System.out.println("Enter Org Name: ");
		String orgname= s1.next();
		
		e1.setId(id);
		e1.setName(name);
		e1.setDept(dept);
		e1.setSalary(salary);
		
		
		a1.setFlatno(flatno);
		a1.setArea(areaString);
		a1.setCity(city);
		a1.setPincode(pincode);
		e1.setAddress(a1);
		
		o1.setRegNo(regno);
		o1.setOrgName(orgname);
		a1.setFlatno(flatno);
		a1.setArea(areaString);
		a1.setCity(city);
		a1.setPincode(pincode);
		
		o1.setAddress(a1);
		
		}

	@Override
	public void displayEmployee() {
		// TODO Auto-generated method stub
		
		System.out.println("Id is :"+e1.getId());
		System.out.println("Name is: "+e1.getName());
		System.out.println("Dept is: "+e1.getDept());
		System.out.println("Salary is: "+e1.getSalary());
		
		System.out.println("FlatNo is: "+a1.getFlatno());
		System.out.println("Area Is: "+a1.getArea());
		System.out.println("city is: "+a1.getCity());
		System.out.println("Pincode Is: "+a1.getPincode());
		
		System.out.println("Enter Org Details");
		System.out.println("Reg No.: "+o1.getRegNo());
		System.out.println("Org Name: "+o1.getOrgName());
	}
		
}
