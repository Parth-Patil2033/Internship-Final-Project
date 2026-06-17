package com.synchronization.demo;

import java.security.PublicKey;

public class Data extends Thread{
	Parent p1;
	
	public Data(Parent p1) {  //constructor injection
		super();
		this.p1 = p1;
	}

	public void run() {
		
		p1.demo();
	}
}
