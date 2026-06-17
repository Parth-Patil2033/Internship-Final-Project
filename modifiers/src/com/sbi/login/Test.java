package com.sbi.login;

public class Test {
	public static void main(String[] args) {
		Parent p1=new Parent();
		System.out.println(p1.id); //Default access modifier accessible in same package non subclass (different class) also.
	}

}
