package com.sbi.loan;

public class Test {
	public static void main(String[] args) {
		Parent p1=new Parent();
		Parent p2=new Parent();
		
		 p1.start(); //It runs program simultaneously.
		 p2.start();
		//p1.run(); //It runs program like normal method and runs program sequentially.  
		//p2.run();
	}
}
