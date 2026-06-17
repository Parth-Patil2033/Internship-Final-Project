package com.sbi.loan;

public class Parent extends Thread {
	public void run() {
		for(int i=50;i<=100;i++) {
			System.out.println(i);
		}
	}
}
