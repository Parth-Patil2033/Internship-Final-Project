package com.amazon.login;
//copy Constructor Constructor
public class Test {
	public static void main(String[] args) {
		Demo d1 = new Demo(50); 
		Demo d2 = new Demo(d1); //we simply passing d1 to another  constructor which copy the first constructor.
		d2.display();
	}
}
