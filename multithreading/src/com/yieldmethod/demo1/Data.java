package com.yieldmethod.demo1;

public class Data implements Runnable{

	@Override
	public void run() {
		for(int i=11;i<=20;i++) {
			System.out.println(i);
			Thread.yield();
		}
		
	}

}
