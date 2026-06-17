package com.sbi.contacts;
import java.util.Scanner;

public class EmployeeBusiness {
	Employee e1=new Employee();
	public void getData() {
		Scanner s1= new Scanner(System.in);
		System.out.println("Enter Employee ID:");
		int id=s1.nextInt();
		System.out.println("Enter Employee Name:");
		String name=s1.next();
		System.out.println("Enter Employee city:");
		String city=s1.next();
		System.out.println("Enter Employee dept:");
		String dept=s1.next();
		System.out.println("Enter Employee salary:");
		float salary=s1.nextFloat();
		e1.setId(id);
		e1.setName(name);
		e1.setCity(city);
		e1.setDept(dept);
		e1.setSalary(salary);
		
	}
	
	public void displayData() {
		System.out.println("ID:"+e1.getId());
		System.out.println("Name:"+e1.getName());
		System.out.println("city:"+e1.getCity());
		System.out.println("dept:"+e1.getDept());
		System.out.println("salary:"+e1.getSalary());
		
		
	}
	

}
