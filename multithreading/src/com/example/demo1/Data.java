package com.example.demo1;

import java.util.Iterator;

public class Data extends Thread{
	public void run() {
		for(int i=0;i<=50;i++) {
			System.out.println(i);
		}
	}
	
	public void demo() {
		for(int i=100;i<=150;i++) {
			System.out.println(i);
		}
	}
}
