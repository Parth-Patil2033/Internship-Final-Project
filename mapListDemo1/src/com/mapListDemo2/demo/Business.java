package com.mapListDemo2.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Business {
	
	public void data() {
		
		//Address For the Org
		Address ad1 = new Address(100,"AB","Pune",400123);
		
		List<Address> ll1 = new ArrayList<Address>();
		ll1.add(ad1);
		
		Address ad2 = new Address(101,"CD","Mumbai",401126);
		
		List<Address> ll2 = new ArrayList<Address>();
		ll2.add(ad2);
		
		//CEO address
		Address ad3 = new Address(10,"Sector A","Pune",400123);
		Address ad4 = new Address(11,"Sector B","Thane",401126);
		
		//Employee address
		Address ad5 = new Address(21,"sector 1","Navi Mumbai",401127);
		Address ad6 = new Address(32,"Sector 7", "Kolhapur",412147);
		Address ad7 = new Address(43,"Sector 5","Karad",415110);
		Address ad8 = new Address(54,"Sector 12","Sangli",417502);
		Address ad9 = new Address(65,"Sector 2","Pune",400123);
		Address ad10 = new Address(76,"Sector 9","Satara",400109);
		
		//Employee Details
		Employee e1 = new Employee(1, "Max", 40000, ad5);
		Employee e2 = new Employee(2, "Tim", 45000, ad6);
		Employee e3 = new Employee(3, "Joe", 55000, ad7);
		
		List<Employee> l1 = new ArrayList<Employee>();
		l1.add(e1);
		l1.add(e2);
		l1.add(e3);
		
		Employee e4 = new Employee(4, "Onkar", 25000, ad8);
		Employee e5 = new Employee(5, "Jay", 32000, ad9);
		Employee e6 = new Employee(6, "Sujal", 70000, ad10);
		
		List<Employee> l2 = new ArrayList<Employee>();
		l2.add(e4);
		l2.add(e5);
		l2.add(e6);
		
		//CEO Details
		CEO c1 = new CEO(51, "Rahul Pawar", 95000, ad3);
		CEO c2 = new CEO(91, "Nitish Kumar", 100000, ad4);
		
		//Dept Details
		Dept d1 = new Dept(201, "Dev",l1);
		
		List<Dept> dl1 = new ArrayList<Dept>();
		dl1.add(d1);
		
		Dept d2 = new Dept(301, "QA", l2);
		
		List<Dept> dl2 = new ArrayList<Dept>();
		dl2.add(d2);
		
		//Org Details
		Org o1 = new Org(1001, "TCS", ll1, c1,dl1);
		Org o2 = new Org(1002, "Wipro", ll2, c2,dl2);
		
		Map<Integer, Org> m1 = new HashMap<Integer, Org>();
		m1.put(1, o1);
		m1.put(2, o2);
		
		for(Map.Entry<Integer, Org> m:m1.entrySet())
		{
			System.out.println(m.getValue()+" "+m.getValue());
		}
	}
}
