package com.arraylistmethods.example;
//For Each Loop Example
import java.util.ArrayList;
import java.util.List;

public class Demo {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<Integer>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
//		This is size() and get() are the ArrayList() methods
//		for(int i=0;i<l1.size();i++) {
//			System.out.println(l1.get(i));
//		}
//The For Each loop is used for specific data fetching.		
		for(Integer i:l1) {
			System.out.println(i);
		}
	}
}
