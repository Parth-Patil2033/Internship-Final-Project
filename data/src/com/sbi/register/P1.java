package com.sbi.register;

public class P1 extends GrandParent {
	static{
		System.out.println("This is Static block of parent");
	}
	
	{
		System.out.println("this is non static block of parent");
		
	}
	
	public P1() {
		System.out.println("This is parent Constructor");
	}
	
}
