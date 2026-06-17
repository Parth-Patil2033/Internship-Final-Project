package com.yieldmethod.demo1;
//Yield Method by using Runnable Interface.
public class Parent implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println(i);
			Thread.yield();
		}
		
	}
	
}
