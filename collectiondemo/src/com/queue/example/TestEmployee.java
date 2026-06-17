package com.queue.example;

import java.util.PriorityQueue;

public class TestEmployee {
		public static void main(String[] args) {
			
			Employee e1 = new Employee();
			e1.setId(101);
			e1.setName("ABC");
			e1.setDept("CSE");
			e1.setCity("Karad");
			
			Employee e2 = new Employee();
			e2.setId(102);
			e2.setName("PQR");
			e2.setDept("AI");
			e2.setCity("Pune");
			
			Employee e3 = new Employee();
			e3.setId(103);
			e3.setName("LMN");
			e3.setDept("DS");
			e3.setCity("Mumbai");
			
			PriorityQueue<Employee> p1 =new PriorityQueue<Employee>();
			p1.add(e1);
			p1.add(e2);
			p1.add(e3);
			
			System.out.println(p1);
		}
}
