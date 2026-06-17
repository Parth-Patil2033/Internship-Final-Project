package com.sbi.demo2;

public class P2 extends Thread {
	public void run() {
		for(int i=100;i<=150;i++) {
			System.out.println(i);
		}
	}
}
