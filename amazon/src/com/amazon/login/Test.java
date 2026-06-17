package com.amazon.login;

import java.util.Scanner;

public class Test {
       public static void main(String[] args) {
		
    	   System.out.println("College Management System");
    	   System.out.println("1.Student");
    	   System.out.println("2.Admin");
    	   System.out.println("3.Teacher");
    	   System.out.println("4.NonTeaching");
    	   
    	   Scanner s3= new Scanner(System.in);
    	   System.out.println("Enter Your Choice:");
    	   int x=s3.nextInt();
    	   
    	   switch (x) {
		   case 1: {
			  
			  StudentBusiness s1=new StudentBusiness();
			  s1.getData();
			  s1.displayData();
			  break;
			  
		  	}
		  case 2:{
			  AdminBusiness a1=new AdminBusiness();
			  a1.getData();
			  a1.displayData();
			  break;
			 
		  }
		  case 3:{
			  TeacherBusiness t1 = new TeacherBusiness();
			  t1.getData();
			  t1.displayData();
			  break;
			  
		  }
		  case 4:{
			  NonTeachingBusiness n1=new NonTeachingBusiness();
			  n1.getData();
			  n1.displayData();
			  break;
			  }
		  
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + x);
		}
       }
}
