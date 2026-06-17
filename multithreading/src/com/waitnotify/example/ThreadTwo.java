package com.waitnotify.example;

public class ThreadTwo extends Thread {
	Parent p1;

	public ThreadTwo(Parent p1) {
		super();
		this.p1 = p1;
	}
	
	public void run() {
		synchronized (p1) {
			System.out.println("We are in ThreadTwo Class");
			System.out.println("ThreadTwo Execution start");
			
			try {
				System.out.println("ThreadTwo going in waiting state");
				p1.wait();
				System.out.println("We are back in ThreadTwo");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("ThreadTwo Execution is done");
			p1.notifyAll();
		}
	}
}
