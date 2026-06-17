package com.example.demo;
//While loop
public class Test {
	public static void main(String[] args) {
		System.out.println("Program Start Here");
		int i=1;
		while(i<=100) //first check the condition.
		{
			if(i%2!=0) {
				System.out.println(i);
			}			
			i++;
		}
		System.out.println("Program End Here");
	}
}
