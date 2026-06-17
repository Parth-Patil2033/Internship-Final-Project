package com.yieldmethod.demo;

public class Test {
	public static void main(String[] args) {
		Data d1=new Data();
		Parent p1=new Parent();
		Demo d2=new Demo();
		
		d1.start();
		p1.start();
		d2.start();
	}
}
