package com.sbi.register;

public class GrandParent {
	static {
		System.out.println("This is static block of GrandParent");
	}
	
	{
		System.out.println("This is non-static block of GrandParent");
	}
	
	public GrandParent() {
		System.out.println("This is Grandparent constructor");
	}
}
