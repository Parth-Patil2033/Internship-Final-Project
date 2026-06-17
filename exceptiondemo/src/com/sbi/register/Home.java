package com.sbi.register;

import java.util.Scanner;

public class Home {
	
	public static void main(String[] args) {
		
		Scanner s1 = new Scanner(System.in);
		try {
			System.out.println("This is outer try block");
			System.out.println("Enter 1st No.: ");
			int a=s1.nextInt();
			//If this outer try block runs then only its outer finally block runs.
			//If the error is occur in Outer try block then its goes to its outer catch block.
			try {
				 System.out.println("Inner try block");
				 System.out.println("Enter 2nd No.: ");
				 int b=s1.nextInt();
				//If this Inner try block runs then only its Inner finally block runs.
				//If the error is occur in Inner try block then its goes to its Inner catch block.
				 try {
					System.out.println("Inner Inner try Block");
					int c=a/b;
					System.out.println("Result is: "+c);
					//If this Inner Inner try block runs then only its Inner Inner finally block runs.
					//If the error is occur in Inner Inner try block then its goes to its Inner Inner catch block.
				} 
				 catch (Exception e) {
					System.out.println("This is Inner Inner catch block");
				}
				finally {
					System.out.println("This is Inner Inner Finally Block");
				}
			} 
			catch (Exception e) {
				System.out.println("This Inner catch block");
			}
			finally {
				System.out.println("This Inner finally Block");
			}
		} 		
		catch (Exception e) {
			System.out.println("This is Outer Catch Block");		
		}
		finally {
			System.out.println("This is Outer finally Block");
		}
	}

}
//Note :In try Block we can write try,catch,finally.
//Similarly:In catch block we can write try,catch,finally.
//Similarly: In finally block we can write try,catch,finally.