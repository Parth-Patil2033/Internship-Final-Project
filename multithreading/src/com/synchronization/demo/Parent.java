package com.synchronization.demo;
//Synchronization: 1) Method Synchronization using Thread
public class Parent extends Thread{
	
		public synchronized void demo() {
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
	}

}
