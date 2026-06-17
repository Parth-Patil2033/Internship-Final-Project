package com.irctc.payment.upi;

public class Demo {
	//This is a non static block
	{
		System.out.println("Hello ,This is a non static block ");
	}

	public static void main(String[] args) {
		System.out.println("This is a main method");
		Demo d1 = new Demo();  // this is object creation of the class Demo in the main method for printing the Non static block.
		Demo d2 = new Demo();  // if we write the object 2 times it will print the 2 times.	
		
	}
}
