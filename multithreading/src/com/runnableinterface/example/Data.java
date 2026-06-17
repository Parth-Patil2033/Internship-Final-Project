package com.runnableinterface.example;

public class Data implements Runnable{

	@Override
	public void run() {
		for(int i=20;i<30;i++) {
			System.out.println(i);
		}
		
	}

}
