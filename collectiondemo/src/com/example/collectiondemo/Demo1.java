package com.example.collectiondemo;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {
	public static void main(String[] args) {
		//Here we pass List(Entity)<Integer> & also in ArrayList<Integer>
		//Which accept the Only integer values.  
		List<Integer> l1 = new ArrayList<Integer>(); //<generic Collection>
		
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		
		System.out.println(l1);
	}
}
