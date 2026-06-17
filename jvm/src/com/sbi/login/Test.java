package com.sbi.login;

public class Test {
	int id = 10;
	void demo() 
	{
		System.out.println("This is demo method of test class");
	}
	
	public static void main(String[] args) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		Test t1=(Test) Class.forName("com.sbi.login.Test").newInstance();
		System.out.println(t1.id);
		t1.demo();
	}
}
