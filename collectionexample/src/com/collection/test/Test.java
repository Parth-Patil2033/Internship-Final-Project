package com.collection.test;

import com.collection.entity.Student;
import com.collection.serviceimple.CreateServiceImple;
import com.collection.serviceimple.FetchServiceImple;

public class Test {
	public static void main(String[] args) {
		
		CreateServiceImple c1=new CreateServiceImple();
		c1.addStudent();
		FetchServiceImple f1=new FetchServiceImple();
		f1.fetchStudent();

	}
}
