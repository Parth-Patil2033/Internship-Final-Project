package com.propertiesDemo.demo;

import java.util.Properties;

public class Demo {
	public static void main(String[] args) {
		Properties p1 = new Properties();
		p1.put(1, "Pune");
		p1.put(2, "Hyd");
		p1.put(3, "Delhi");
		p1.put(4, "Karad");
		
		System.out.println(p1.isEmpty());
//		System.out.println(p1);
//		p1.clear();
//		System.out.println(p1.remove(1));
//		System.out.println(p1.contains(2));
//		
		
	}
}
