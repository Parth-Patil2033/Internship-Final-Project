package com.sbi.demo;

public class P2 extends Thread{
	public void run() {
		for(int i=0;i<=50;i++) {
			System.out.println(i);
		}
	}
}
