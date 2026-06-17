package com.clone.example;

public class TestData {
	public static void main(String[] args) throws CloneNotSupportedException {
		Data d1=new Data();//Object Creation
		Data d2=(Data) d1.clone(); //Reference 4th way creating object.
		d1.setId(101);
		d2.setId(102);
		System.out.println(d1.getId());
		System.out.println(d2.getId());
		
	}
}
