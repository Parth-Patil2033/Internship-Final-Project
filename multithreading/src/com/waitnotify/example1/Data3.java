package com.waitnotify.example1;

public class Data3 implements Runnable{
    Parent p1;
    
	public Data3(Parent p1) {
		super();
		this.p1 = p1;
	}

	@Override
	public void run() {
		synchronized (p1) {
			System.out.println("we are in Data3 class");
			System.out.println("Data3 class Execution Started ");
			System.out.println("Data 3 class execution Done");
			p1.notifyAll();
		}
		
	}

}
