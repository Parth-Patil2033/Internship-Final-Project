package com.waitnotify.example;

public class ThreadThree extends Thread{
	Parent p1;

	public ThreadThree(Parent p1) {
		super();
		this.p1 = p1;
	}
	
	public void run() {
		synchronized (p1) {
			System.out.println("we are in ThreadThree Class");
			System.out.println("ThreadThree Execution is Started");
			System.out.println("ThreadThree Execution Done");
			p1.notifyAll();
		}
	}
}
