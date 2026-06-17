package com.example.demo;
//do-while Example for printing even no. from 100 to 1.
public class Demo1 {
	public static void main(String[] args) {
		System.out.println("Program Start here");
		int i =100;
		do {
			if (i%2==0) {
				System.out.println(i);
			}
			i--;
		} while (i>=2);
		System.out.println("Program Ends Here");
	}
}
