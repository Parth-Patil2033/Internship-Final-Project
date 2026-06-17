package com.yieldmethod.demo;

public class Demo extends Thread{
	public void run() {
		for(int i=500;i<=520;i++) {
			System.out.println(i);
			Thread.yield();//It gives priority to the others to execute first.
		}
	}
}
