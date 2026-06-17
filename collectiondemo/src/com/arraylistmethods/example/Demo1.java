package com.arraylistmethods.example;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {
	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<Integer>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
		
		List<Integer> l2=new ArrayList<Integer>();
		l2.add(100);
		l2.add(200);
		l2.add(0,500); //500 add at index 0.
		l2.remove(2); //It removes no. which Present at index 2;
		//l2.removeAll(l2); //It removes all.
		l2.clear(); //It clears all Data
		//l2.addAll(l1);//addAll() methods adds the l1 into l2
		
		System.out.println(l2);
	}
}
