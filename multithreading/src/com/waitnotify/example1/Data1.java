package com.waitnotify.example1;

public class Data1 implements Runnable{
	Parent p1;
	
	public Data1(Parent p1) {
		super();
		this.p1 = p1;
	}

	@Override
	public void run() {
		synchronized (p1) {
			System.out.println("WE are in Data 1 Class ");
			System.out.println("we are started execution in Data 1 class");
			
			 try {
				p1.wait();
				System.out.println("we are back in Data1 Class");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 
			 System.out.println("we done the Data 1 class Execution");
			 p1.notifyAll();
		}
		
	}

}
