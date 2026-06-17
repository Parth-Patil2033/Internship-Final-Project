package com.irctc.register.agent;

  public class Demo{
	  
	  static{
		  System.out.println("This is a static block 1");
	  }
	  
	 
	 {
		 System.out.println("This is a Non-Static Block 1");
	 }
	 
	 static{
		 System.out.println("This is a staic block2");
	  }
	 
	 {
		 System.out.println("This is a Non-Static block 2");
	 }
	 
	 public static void main(String [] args){
		 Demo d1= new Demo();
	 }
  }
  
