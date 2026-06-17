package com.sbi.loan;


//this is open close concept
public class Child {
	 
	void deom()
	{
		Parent p1 = new Parent();
		p1.display(); // In this, we create object of parent final class which has final method display. 
		//after we can extend the code.
		System.out.println("Hello");
	}
	
}
