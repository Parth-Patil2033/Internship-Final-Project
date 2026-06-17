package com.irctc.History;

public class Test {
	
	public Test()
	{
		System.out.println("This is a constructor");
		
	}
	
	{
		System.out.println("This is a non-static block");
		
	}
	
	public static void main(String [] args){
		Test t1= new Test();
		Test t2= new Test();      //Whenever the Non-static block and constructor is there then it will first executes the non-static block 
	}                             //Because the new keyword calls the non static block and after that Test(); constructor will execute.

}

