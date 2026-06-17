package com.arraylistmethods.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Data {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<Integer>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
		
//		Iterator<Integer> i = l1.iterator();
//		while(i.hasNext()) {
//			System.out.println(i.next());
//				}
		ListIterator<Integer> i1=l1.listIterator();
		while(i1.hasNext()) {
			System.out.println(i1.next());
		}
		
		System.out.println("After reverse");
		
		while(i1.hasPrevious()) {
			System.out.println(i1.previous());
		}
	}
}
