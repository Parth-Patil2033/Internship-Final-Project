package com.yieldmethod.demo1;

public class Test {
	public static void main(String[] args) {
		Runnable r1=new Parent();
		Runnable r2=new Data();
		Runnable r3=new Demo();
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		Thread t3 = new Thread(r3);
		
		t1.start();
		t2.start();
		t3.start();
	}
}
