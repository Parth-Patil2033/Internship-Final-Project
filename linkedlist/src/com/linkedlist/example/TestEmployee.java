package com.linkedlist.example;

import java.util.LinkedList;

public class TestEmployee {
		public static void main(String[] args) {
			Employee e1 =new Employee();
			e1.setId(103);
			e1.setName("ABC");
			e1.setSalary(50000);
			e1.setCity("Pune");
			
			Employee e2=new Employee();
			e2.setId(105);
			e2.setName("Jacks");
			e2.setSalary(75000);
			e2.setCity("Karad");
			
			Employee e3=new Employee();
			e3.setId(107);
			e3.setName("Max");
			e3.setSalary(80000);
			e2.setCity("Kolhapur");
			
			LinkedList<Employee> l1 =new LinkedList<Employee>();
			l1.add(e1);
			l1.addFirst(e2);
			l1.offerFirst(e3);
			l1.poll();
			l1.pollFirst();
			
			System.out.println(l1);
		}
}
