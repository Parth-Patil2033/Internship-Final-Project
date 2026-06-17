package com.runnableinterface.example1;

public class Data implements Runnable{

	@Override
	public void run() {
		for(int i=10;i<20 ;i++)
		{
			System.out.println(i);
		}
		
	}

}
