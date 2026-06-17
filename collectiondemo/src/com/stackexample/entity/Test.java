package com.stackexample.entity;

import java.util.Stack;

public class Test {
	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.setId(10);
		e1.setName("A");
		e1.setDept("CSE");
		e1.setSalary(21000);
		e1.setMobileno(213654897);
		
		Address a1 = new Address();
		a1.setFlatno(50);
		a1.setArea("PLM");
		a1.setCity("Pune");
		a1.setPincode(415693);
		
		Org o1 =new Org();
		o1.setName("KBP");
		o1.setRegno(100);
		
		o1.setAddress(a1);
		e1.setAddress(a1);
		
		Employee e2=new Employee();
		e2.setId(11);
		e2.setName("B");
		e2.setDept("CIVIL");
		e2.setSalary(25000);
		e2.setMobileno(22365497);
		
		Address a2 = new Address();
		a2.setFlatno(51);
		a2.setArea("OKN");
		a2.setCity("Karad");
		a2.setPincode(415783);
		
		Org o2 =new Org();
		o2.setName("PQR");
		o2.setRegno(101);
		
		o2.setAddress(a2);
		e2.setAddress(a2);
		
		
		Employee e3=new Employee();
		e3.setId(12);
		e3.setName("C");
		e3.setDept("Mech");
		e3.setSalary(95000);
		e3.setMobileno(2136879457);
		
		Address a3 = new Address();
		a3.setFlatno(52);
		a3.setArea("IJB");
		a3.setCity("Mumbai");
		a3.setPincode(415741);
		
		Org o3 =new Org();
		o3.setName("XYZ");
		o3.setRegno(102);
		
		o3.setAddress(a3);
		e3.setAddress(a3);
		
		Employee e4=new Employee();
		e4.setId(14);
		e4.setName("D");
		e4.setDept("AI");
		e4.setSalary(28000);
		e4.setMobileno(21375397);
		
		Address a4 = new Address();
		a4.setFlatno(54);
		a4.setArea("UHB");
		a4.setCity("Delhi");
		a4.setPincode(415951);
		
		Org o4 =new Org();
		o4.setName("ASD");
		o4.setRegno(105);
		
		o4.setAddress(a4);
		e4.setAddress(a4);
		
		Stack s1= new Stack();
	    s1.push(e1);
	    s1.push(e2);
	    s1.push(e3);
	    
	    System.out.println(s1);
	    
	}
}
