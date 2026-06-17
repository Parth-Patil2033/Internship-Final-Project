package com.sbi.register;

public class Test {
	public static void main(String[] args) {
		Demo d1=new Demo();
		Data d2=new Data();
		d1.setPriority(10);
		d2.setPriority(1);
		d1.start();
		d1.start();
	}
}
