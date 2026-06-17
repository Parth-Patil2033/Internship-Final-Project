package com.synchronization.demo1;


public class Test {
	public static void main(String[] args) {
		Runnable r1 = new Data();
		Runnable r2 = new Parent();
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
	}

}
