package com.sbi.logindemo;

public class Test {
	public static void main(String[] args) {
		Parent c1 = new Child();
		c1.demo();
		c1.display(10);
		Parent p1 = new Parent();
		p1.demo();
		p1.display(11);
	}

}
