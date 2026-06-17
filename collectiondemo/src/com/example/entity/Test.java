package com.example.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class Test {
	public static void main(String[] args) {
		
		ArrayList a1= new ArrayList();
		
		Student s1=new Student();
		s1.setRollno(10);
		s1.setName("A");
		s1.setCity("Satara");
		s1.setPer(90.2f);
		s1.setMobileno(894654);
		s1.setMail("rgfetgwij");
		
		Dept d1=new Dept();
		d1.setDeptid(100);
		d1.setName("cse");
		d1.setBuilding("xyz");
		
		s1.setDept(d1);
		
		Student s2=new Student();
		s2.setRollno(11);
		s2.setName("B");
		s2.setCity("Pune");
		s2.setPer(99.2f);
		s2.setMobileno(865154);
		s2.setMail("rgnffnij");
		
		Dept d2=new Dept();
		d2.setDeptid(101);
		d2.setName("civil");
		d2.setBuilding("lmn");
		
		s2.setDept(d2);
		
		Student s3=new Student();
		s3.setRollno(12);
		s3.setName("C");
		s3.setCity("karad");
		s3.setPer(91.2f);
		s3.setMobileno(894654);
		s3.setMail("rgfdq3gwij");
		
		Dept d3=new Dept();
		d3.setDeptid(102);
		d3.setName("Mech");
		d3.setBuilding("PQR");
		
		s3.setDept(d3);
		
		Student s4=new Student();
		s4.setRollno(13);
		s4.setName("D");
		s4.setCity("Mumbai");
		s4.setPer(95.2f);
		s4.setMobileno(7596654);
		s4.setMail("rgfednq3ndkij");
		
		Dept d4=new Dept();
		d4.setDeptid(104);
		d4.setName("AI");
		d4.setBuilding("EFG");
		
		s4.setDept(d4);
		
		Student s5=new Student();
		s5.setRollno(14);
		s5.setName("E");
		s5.setCity("Thane");
		s5.setPer(92.2f);
		s5.setMobileno(81111654);
		s5.setMail("rgfdmqwjsj");
		
		Dept d5=new Dept();
		d5.setDeptid(105);
		d5.setName("ENTC");
		d5.setBuilding("LMN");
		
		s5.setDept(d5);
		
		Vector<Student> l1 = new Vector<Student>();
		l1.add(s1);
		l1.add(s2);
		l1.add(s3);
		l1.add(s4);
		l1.add(s5);
	
		System.out.println(l1.firstElement());
		System.out.println(l1.lastElement());
		
	}
}
