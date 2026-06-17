package com.example.collectiondemo4;
//Here we use the multithreading (Using Thread) to check whether arraylist is synchrinized or not
public class Data extends Thread{
	Demo d1;

	public Data(Demo d1) {  //Constructor Injection
		super();
		this.d1 = d1;
	}
	
	public void run() {
		d1.display();
	}
}
