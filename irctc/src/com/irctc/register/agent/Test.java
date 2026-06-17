package com.irctc.register.agent;

public class Test {
	{
		System.out.println("This is a non static block 1");
		
	}
	
	{ 
		System.out.println("This is a non static block 2");
		
	}
	
	public static void main(String [] args) {
		Test t1 = new Test(); // Non static block executes whenever it calls.
		Test t2 = new Test();
	}
}
