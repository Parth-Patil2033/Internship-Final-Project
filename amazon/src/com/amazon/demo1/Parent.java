package com.amazon.demo1;

public class Parent {
	
	public Parent() {
		System.out.println("Parent class constructor");
		
	}
	
	public Parent(int x) {
		this();
		System.out.println("Parent class parametrized constructor");
	}
}
