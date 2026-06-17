package com.treeset.example1;

import java.util.Scanner;
import java.util.TreeSet;

public class StudentImple {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Student s1 = new Student();
		
		System.out.println("Enter Id:");
		s1.setId(sc.nextInt());
		
		System.out.println("Enter Name:");
		s1.setName(sc.next());
		
		System.out.println("Enter Dept");
		s1.setDep(sc.next());
		
		System.out.println("Enter Percentage:");
		s1.setPer(sc.nextFloat());
		
		
		System.out.println("Id id"+s1.getId());
		System.out.println("Name is"+s1.getName());
		System.out.println("Dept is"+s1.getDep());
		System.out.println("Percentage is:"+s1.getPer());
		
		TreeSet<Student> t1 = new TreeSet<Student>();
		t1.add(s1);
		
		System.out.println(t1);
		
	}
}
