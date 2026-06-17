package com.example.collectiondemo4;

import java.util.ArrayList;
import java.util.List;

public class Demo extends Thread{
	public synchronized  void display() {
		List<Integer> l1=new ArrayList<Integer>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
		
		for(Integer i:l1) {
			System.out.println(i);
		}
	}
}
