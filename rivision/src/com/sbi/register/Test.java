package com.sbi.register;
//Solid Principles
//Single Responsibility
import java.util.Scanner;

public class Test {
	 public static void main(String[] args) {
		
		 System.out.println("Employee Management System");
		 
		 System.out.println("1.Add Employee");
		 System.out.println("2.Update Employee");
		 System.out.println("3.Delete Employee");
		 System.out.println("4.Fetch Employee");
		 
		 System.out.println("Enter your Choice");
		 
		 Scanner s1=new Scanner(System.in);
		 int x=s1.nextInt();
		 switch(x) {
		 case 1:{
			 Create c1 = new Create();
			 c1.addEmployee();
			 break;
		 }
		 
		 case 2:{
			 Update u1 = new Update();
			 u1.updateEmployee(x);
			 break;
			 
		 }
		 
		 case 3:{
			 Delete d1 = new Delete();
			 d1.deleteEmployee(x);
			 break;
		 }
		 
		 case 4:{
			 Fetch f1= new Fetch();
			 f1.fetchEmployee();
			 break;
		 }
		 default:
			 throw new IllegalArgumentException("unexpected value: "+x);
		 }
		 
	}
}
