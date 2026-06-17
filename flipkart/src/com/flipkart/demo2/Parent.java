package com.flipkart.demo2;
@FunctionalInterface	 //we can denote the functional Interface by   @FunctionalInterface
						//This is called as data annotation
						// if we want only one abstract method in interface then we use @FunctionalInterface
public interface Parent {
	//final static int a=10;
	int a=10;   	 		//here in Interface the variable at Class level is By default FInal,
							//and Static and after initialization we need to assign value on that line.
	String name="joe";
	
	abstract void display();
	//If interface contains only one Abstract method that interface we can called as a functional interface
	//void demo();

}

