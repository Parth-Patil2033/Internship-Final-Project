package com.listExample.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {
	public static void main(String[] args) {
		Employee e1 =new Employee(101,"Max",12000);
		Employee e2= new Employee(102,"Tim",45000);
		Employee e3= new Employee(103,"Abhijit",25000);
		Employee e4= new Employee(104,"aditya",50000);
		Employee e5= new Employee(105,"sujal",65000);
		Employee e6= new Employee(106,"Jay",20000);
		
		List<Employee> l1 = new ArrayList<Employee>();
		l1.add(e1);
		l1.add(e2);
		l1.add(e3);
		
		List<Employee> l2=new ArrayList<Employee>();
		l2.add(e4);
		l2.add(e5);
		l2.add(e6);
		
		Org o1 = new Org();
		o1.setRegNo(1010);
		o1.setName("TCS");
		o1.setList(l1);
		
		Org o2 = new Org();
		o2.setRegNo(1111);
		o2.setName("Wipro");
		o2.setList(l2);
		
		Map<Integer, Org> m1 = new HashMap<Integer, Org>();
		m1.put(1010, o1);
		m1.put(1111, o2);
		
		System.out.println(m1);
		
	}
}
