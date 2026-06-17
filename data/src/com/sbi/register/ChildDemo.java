package com.sbi.register;

public class ChildDemo extends P1 {
	static {
		System.out.println("This is Static block of child");
	}
	
	{
		System.out.println("This Is non static block of child");
		
	}
	public static void main(String[] args) {
		System.out.println("This is Main Method");
	}
	
	public ChildDemo() 
	{
		System.out.println("This is Constructor of child");
	}
}
