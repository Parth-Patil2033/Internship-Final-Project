package com.example.example;

import java.util.Scanner;

public class Example {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 1st No.: ");
		int a=sc.nextInt();
		
		System.out.println("Enter 2nd No.: ");
		int b=sc.nextInt();
		
		System.out.println("Enter 3rd No.: ");
		int c=sc.nextInt();
		
        if (a == b && b == c) {
            System.out.println("All numbers are equal");
        } else if (a == b && a > c) {
            System.out.println("1st No. "+a + " and 2nd No. " + b + " are greatest");
        } else if (a == c && a > b) {
            System.out.println("1st No. "+a + " and 3rd No. " + c + " are greatest");
        } else if (b == c && b > a) {
            System.out.println("2nd No. "+b + " and 3rd No. " + c + " are greatest");
        } else if (a > b && a > c) {
            System.out.println(a + " is greatest");
        } else if (b > c) {
            System.out.println(b + " is greatest");
        } else {
            System.out.println(c + " is greatest");
        }
		
	}
}
