package com.flipkart.login;

public abstract class Product {
	abstract void display();
	
	void show() {
		System.out.println("This is show method of product class");
	}
	
	public Product() {
		System.out.println("Thid is Product class constructor");
	}
}
