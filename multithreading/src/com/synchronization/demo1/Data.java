package com.synchronization.demo1;

public class Data implements Runnable{
	Parent p1;
	
	public Data(Parent p1) {
		super();
		this.p1 = p1;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		p1.demo();
	}

}
