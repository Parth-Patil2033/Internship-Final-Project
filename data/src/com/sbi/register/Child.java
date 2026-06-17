package com.sbi.register;

public class Child extends Parent {
	static void display(float salary) {
	      System.out.println("Hello");
	}
	public static void main(String[] args) {
		Parent p1=new Child();
		p1.display();
		p1.display(0);
		p1.display("Parent");
		display(12.f);
	}

}
