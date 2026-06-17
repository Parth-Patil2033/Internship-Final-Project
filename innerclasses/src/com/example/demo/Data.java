package com.example.demo;

public class Data {
	int x=10;
	
	class client{  
		//This is inner class used to achieve security.
		int y=20;
		void display() {
			
			System.out.println(x);
			System.out.println(this.y); //"this" means print value of y of client class only.
			System.out.println("This is display method");
		}
	}
}
