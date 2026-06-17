package com.runnableinterface.example;

import java.util.Iterator;

public class Client implements Runnable{

	@Override
	public void run() {
		for(int i=11;i<20;i++) {
			System.out.println(i);
		}
		
	}
	
}
