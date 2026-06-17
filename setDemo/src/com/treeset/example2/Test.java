package com.treeset.example2;

import java.util.TreeSet;

public class Test {
		public static void main(String[] args) {
			
			Student s1 = new Student(101,"ABC","Karad");
			Student s2 = new Student(102,"ABC","Karad");
			Student s3 = new Student(103,"ABC","Karad");
			Student s4 = new Student(104,"ABC","Karad");
			
			TreeSet<Student> t1=new TreeSet<Student>(new StudentBusiness());
			t1.add(s1);
			t1.add(s2);
			t1.add(s3);
			t1.add(s4);
			
			System.out.println(t1);
		}
}
