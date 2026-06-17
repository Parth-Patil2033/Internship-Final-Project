package com.flipkart.demo;

public class Test {
	
	public static void main(String[] args) {
		
		Parent p1=new GrandChild();
		p1.display();
		
		Child c1=new GrandChild();
		c1.show();
	}

}
