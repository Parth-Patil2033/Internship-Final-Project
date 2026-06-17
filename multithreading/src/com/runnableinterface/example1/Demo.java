package com.runnableinterface.example1;

public class Demo implements Runnable{

	@Override
	public void run() {
		for(int i=50;i<60;i++)
		{
			System.out.println(i);
		}
		
	}

}
