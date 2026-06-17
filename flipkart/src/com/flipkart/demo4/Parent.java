package com.flipkart.demo4;
//we can write the concrete method in the interface if only the method is static , default , private.
public interface Parent {
	
	void display();
	static void demo()
	{
		System.out.println("This is Static Method ");
		
	}
	default void show() {
		
		System.out.println("This is Method");
	}
	private void data() {
		System.out.println("This is data Method");
	}
}
//this is also @Functional Interface because here is only one abstract method that is void display();  
