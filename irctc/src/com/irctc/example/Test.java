package com.irctc.example;

public class Test {
       static{
    	   System.out.println("This is static block of the test class");
       }
       {
    	   System.out.println("This is non-static block of the test class");
       }
       
       public Test() {
    	   System.out.println("This is constructor of the Test class");
       }
       
       public static void main(String [] args)
       {
    	   Data d1 = new Data();
    	   Test t1 = new Test();
    	   Data d2 = new Data();
    	   Test t2 = new Test();
      
       }   
       
}
// continue in inheritance         