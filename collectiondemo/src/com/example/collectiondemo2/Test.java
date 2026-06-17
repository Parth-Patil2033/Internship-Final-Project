package com.example.collectiondemo2;

import java.util.ArrayList;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		Employee e1= new Employee();
		e1.setId(101);
		e1.setName("Max");
		e1.setDept("CSE");
		e1.setCity("Karad");
		e1.setSalary(100000);
		
		Employee e2= new Employee();
		e2.setId(102);
		e2.setName("Jacks");
		e2.setDept("ENTC");
		e2.setCity("Satara");
		e2.setSalary(10000);
		
		Employee e3= new Employee();
		e3.setId(103);
		e3.setName("Tim");
		e3.setDept("Dev");
		e3.setCity("Pune");
		e3.setSalary(200000);
		
		Employee e4= new Employee();
		e4.setId(104);
		e4.setName("Abhijit");
		e4.setDept("Civil");
		e4.setCity("Mumbai");
		e4.setSalary(300000);
		
		List<Employee> l1= new ArrayList<Employee>();
		l1.add(e1);
		l1.add(e2);
		l1.add(e3);
		l1.add(e4);
		
		System.out.println(l1);
		
	}
}
