package com.threadgrroup.demo;

public class Test {
	public static void main(String[] args) {
		Data d1 = new Data();
		Demo d2 = new Demo();
		Parent p1 = new Parent();
		Product p2 = new Product();
		
		ThreadGroup tt1 = new ThreadGroup("ABC");
		Thread t1 = new Thread(tt1,p1);
		t1.start();
		Thread t2 = new Thread(tt1,p2);
		t2.start();
		
		ThreadGroup tt2 = new ThreadGroup("PQR");
		Thread t3 = new Thread(tt2,d1);
		t3.start();
		Thread t4 = new Thread(tt2,d2);
		t4.start();
		
		//t1.stop();
        //System.out.println(tt1.getName());
        //System.out.println(tt2.getName());
	}
}
