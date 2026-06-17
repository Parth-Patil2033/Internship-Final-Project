package com.runnableinterface.example;

public class Test {
	public static void main(String[] args) {
		Client c1 = new Client();
		Data d1 = new Data();
		Runnable r1=new Client();
		Runnable r2=new Data();
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		
	}
}
