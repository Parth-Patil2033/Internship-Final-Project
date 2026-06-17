package com.mapExample.demo2;

import java.util.HashMap;
import java.util.Map;

public class Test {
	public static void main(String[] args) {
		Map<Integer,Employee>m1=new HashMap<Integer, Employee>();
		Employee e1 = new Employee();
		e1.setId(101);
		e1.setName("Tim");
		e1.setSalary(11000);
		e1.setDept("Dev");
		e1.setCity("Pune");
		
		Employee e2=new Employee(102,"Max",10000,"HR","Mumbai");
		
		m1.put(1, e1);
		m1.put(2, e2);
		//System.out.println(m1);
		
	   for(Map.Entry<Integer ,Employee> x:m1.entrySet())
	   {
		   System.out.println(x.getKey()+""+x.getValue());
	   }
		
	}
}
