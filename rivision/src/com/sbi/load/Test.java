package com.sbi.load;

public class Test {
	public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
//Accessing data without creating object.
		Class c1 = Class.forName("com.sbi.load.Data");
		System.out.println(c1.getName());
		Data d1 = (Data) c1.newInstance();
		d1.demo();
		
		
	}
}
