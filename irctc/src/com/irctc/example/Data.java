package com.irctc.example;

public class Data {
      static
          {
    	  System.out.println("This is static block of data class");
    	  }
      
         {
    	  System.out.println("This is non-static block of the data class");
         }
         
      public Data() {
    	  System.out.println("This is constructor of the data class");
      }   
      
      
}
