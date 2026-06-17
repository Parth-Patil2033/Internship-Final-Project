package com.example.demo;

public class Parent {
	
	 void display() {
		System.out.println("This is display method");
	//Here we write the inner class in method .
	 class Demo{
		
		void show() {
			System.out.println("This is Show method");
		}		

	}
	  //The inner class is present inside the method so it is local.
	  // so, we need to create object of inner class inside the method.
	 	Demo d1=new Demo();
		d1.show();
	
   }
}