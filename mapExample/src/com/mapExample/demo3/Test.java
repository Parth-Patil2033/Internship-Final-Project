package com.mapExample.demo3;

import java.util.HashMap;
import java.util.Map;

import com.mapExample.demo2.Employee;

public class Test {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setRollno(101);
		s1.setName("Max");
		s1.setDept("AI");
		
		Address a1 = new Address();
		a1.setFlatno(10);
		a1.setArea("ABC");
		a1.setCity("Pune");
		a1.setPincode(412365);
		
		s1.setAddress(a1);
		
		Student s2=new Student();
		s2.setRollno(102);
		s2.setName("Abhijit");
		s2.setDept("CSE");
		
		Address a2 = new Address();
		a2.setFlatno(20);
		a2.setArea("PQR");
		a2.setCity("Mumbai");
		a2.setPincode(412589);
		
		s2.setAddress(a2);
		
		Map<Integer, Student> m1 = new HashMap<Integer, Student>();
		m1.put(1, s1);
		m1.put(2, s2);
		
		System.out.println(m1);
		
	}
}
