package com.yieldmethod.demo;
//Yield method by using Thread
public class Data extends Thread{
	public void run() {
		for(int i=0;i<=120;i++) {
			System.out.println(i);
		}
	}
}
