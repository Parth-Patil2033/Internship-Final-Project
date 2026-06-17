package com.example.collectiondemo;

import java.util.Scanner;

//Take array from user input and print the greater no. from this.
public class Demo {
	public static void main(String[] args) {
		int arr[]=new int[5];
		Scanner scanner = new Scanner(System.in);
		for(int i=0;i<5;i++) {
			arr[i]=scanner.nextInt();
		}
		
		int max = arr[0];
		for(int i=0;i<5;i++) {
			if (arr[i]>max) {
				max=arr[i];
			}
		}
		
		System.out.println(+max);
	}
}
