package com.sbi.demo2;

public class P3 extends Thread{
	public void run() {
		for(int i=150;i<=200;i++) {
			System.out.println(i);
		}
	}
}
