package com.practice.demo0;

public class Demo {
	
		int b=21;
		static String city="Karad";
		
		public static void main(String[] args) {
			int a=50;
			String name="Parth";
			Demo d1 = new Demo();
			d1.b=25;
			Demo.city="Pune";
			System.out.println("No is:"+a);
			System.out.println("Name is:"+name);
			
			System.out.println("B is:"+d1.b);
			System.out.println("City is:"+Demo.city);
		}
}
