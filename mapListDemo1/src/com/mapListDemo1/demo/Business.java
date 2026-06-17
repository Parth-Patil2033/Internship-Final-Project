package com.mapListDemo1.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Business {
		
	public void data()
	{
	
		Student s1= new Student(101,"Parth","Karad");
		Student s2= new Student(102,"Tim","Mumbai");
		Student s3=new Student(103,"Tom","Pune");
		
		List<Student> l1 = new ArrayList<Student>();
		l1.add(s1);
		l1.add(s2);
		l1.add(s3);
	
	    Student s4= new Student(104,"MAx","Delhi");
	    Student s5= new Student(105,"Jay","satara");
	    Student s6= new Student(106,"Joe","Kolhapur");
	    
	    List<Student> l2 = new ArrayList<Student>();
	    l2.add(s4);
	    l2.add(s5);
	    l2.add(s6);
	    
	    Student s7 = new Student(107,"Surya","Pune");
	    Student s8 = new Student(108,"Onkar","solapur");
	    Student s9 = new Student(109,"Surya","sangli");
	    
	    List<Student> l3= new ArrayList<Student>();
	    l3.add(s7);
	    l3.add(s8);
	    l3.add(s9);
	    
	    Student s10 = new Student(110,"Abhi","Navi Mumbai");
	    Student s11= new Student(111,"Sujal","miraj");
	    Student s12= new Student(112,"Aditya","pune");
	    
	    List<Student> l4 = new ArrayList<Student>();
	    l4.add(s10);
	    l4.add(s11);
	    l4.add(s12);
	    
	    Dept d1 = new Dept(500,"CS",l1);
	    Dept d2 = new Dept(501,"Mech",l2);
	    Dept d3 = new Dept(502,"Civil",l3);
	    Dept d4 = new Dept(503,"AI",l4);
	    
	    List<Dept> dd1=new ArrayList<Dept>();
	    dd1.add(d1);
	    dd1.add(d2);
	    
	    List<Dept> dd2= new ArrayList<Dept>();
	    dd2.add(d3);
	    dd2.add(d4);
	    
	    College c1 = new College(1001,"KBP",dd1);
	    College c2 = new College(1010,"SGM",dd2);
	    
	    Map<Integer, College> mm1 = new HashMap<Integer, College>();
	    mm1.put(1, c1);
	    mm1.put(2, c2);
	    
	    for(Map.Entry<Integer, College> m:mm1.entrySet())
	    {
	    	System.out.println(m.getKey()+""+m.getValue());
	    }
	    
	    
	}
}
