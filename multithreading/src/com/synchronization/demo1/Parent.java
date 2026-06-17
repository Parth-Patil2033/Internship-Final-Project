package com.synchronization.demo1;
//Synchronization: 1) Method Synchronization using runnable interface
public class Parent {
	
	public synchronized void demo() {
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
	}
}
