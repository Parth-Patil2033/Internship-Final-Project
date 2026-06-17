package com.sbi.demo;

public class P1 extends Thread{
	public void run() {
		for(int i=100;i<=150;i++) {
			System.out.println(i);
		}
	}
}
