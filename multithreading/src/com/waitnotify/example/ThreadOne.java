package com.waitnotify.example;

public class ThreadOne extends Thread{
	
	Parent p1;

	public ThreadOne(Parent p1) {
		super();
		this.p1 = p1;
	}
	
	public void run() 
	{
		synchronized (p1) {
			System.out.println("Hi, we are in ThreadOne class");
			System.out.println("we have started Excecution in ThreadOne Class");
			
			try {
				p1.wait();
				System.out.println("We are back in class ThreadOne");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("ThreadOne Execution is Done");
			p1.notifyAll();
		}
	}
}
