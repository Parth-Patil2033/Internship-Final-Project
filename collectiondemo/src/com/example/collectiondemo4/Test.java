package com.example.collectiondemo4;

public class Test {
	public static void main(String[] args) {
		
		Demo d1 =new Demo();
		Data dd1=new Data(d1);
		Data dd2=new Data(d1);
		dd1.start();
		dd2.start();
		
	}
}
