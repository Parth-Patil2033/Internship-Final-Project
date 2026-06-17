package com.example.collectiondemo3;

import java.util.ArrayList;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setName("A");
		s1.setRollNo(10);
		s1.setPer(89.40f);
		s1.setDept("CSE");
		
		Address a1=new Address();
		a1.setFlatno(1);
		a1.setArea("xya");
		a1.setCity("satara");
		a1.setPincode(652898);
		a1.setState("Mah");
		a1.setCountry("'Ind");
		
		s1.setAddress(a1);
		
		Student s2 = new Student();
		s2.setName("A");
		s2.setRollNo(10);
		s2.setPer(89.40f);
		s2.setDept("CSE");
		
		Address a2=new Address();
		a2.setFlatno(1);
		a2.setArea("xya");
		a2.setCity("satara");
		a2.setPincode(652898);
		a2.setState("Mah");
		a2.setCountry("'Ind");
		
		s2.setAddress(a2);
		
		Student s3 = new Student();
		s3.setName("A");
		s3.setRollNo(10);
		s3.setPer(89.40f);
		s3.setDept("CSE");
		
		Address a3=new Address();
		a3.setFlatno(1);
		a3.setArea("xya");
		a3.setCity("satara");
		a3.setPincode(652898);
		a3.setState("Mah");
		a3.setCountry("'Ind");
		
		s3.setAddress(a3);
		
		Student s4 = new Student();
		s4.setName("A");
		s4.setRollNo(10);
		s4.setPer(89.40f);
		s4.setDept("CSE");
		
		Address a4=new Address();
		a4.setFlatno(1);
		a4.setArea("xya");
		a4.setCity("satara");
		a4.setPincode(652898);
		a4.setState("Mah");
		a4.setCountry("'Ind");
		
		s4.setAddress(a4);
		
		List<Student> l1= new ArrayList<Student>();
		l1.add(s1);
		l1.add(s2);
		l1.add(s3);
		l1.add(s4);
		
		System.out.println(l1);
		//Using For Each Loop:
		//for(Student s:l1)
		//System.out.println(s);
		//or System.out.println(s.getId()); //It fetch only ID.
	}
}
