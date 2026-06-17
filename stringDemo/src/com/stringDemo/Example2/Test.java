package com.stringDemo.Example2;

public class Test {
	public static void main(String[] args) {
//		Data d1 = new Data(scanner.next());
//		System.out.println(d1.getName());
		
		String string = new String("Welcome to the Pune");
		System.out.println(string);
		System.out.println(string.length());
		
		
		StringBuilder str1 = new StringBuilder("Welcome to the Pune");
		System.out.println(str1);
		System.out.println(str1.length());
		
		StringBuffer str2= new StringBuffer("Welcome to the Pune");
		System.out.println(str2);
		System.out.println(str2.length());
	}
}
