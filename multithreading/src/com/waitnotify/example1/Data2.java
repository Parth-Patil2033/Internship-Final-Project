package com.waitnotify.example1;

public class Data2 implements Runnable{
	Parent p1;
	
	
	public Data2(Parent p1) {
		super();
		this.p1 = p1;
	}


	@Override
	public void run() {
		synchronized (p1) {
			System.out.println("We are in Data2 Class");
			System.out.println("we start The Execution of Data2 Class");
			
			try {
				System.out.println("Data2 going in waitting state");
				p1.wait();
				System.out.println("we are back in Data2 class ");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Data2 class execution is Done");
			p1.notifyAll();
		}
		
	}

}
