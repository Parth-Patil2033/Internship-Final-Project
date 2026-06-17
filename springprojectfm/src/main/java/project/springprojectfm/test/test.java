package project.springprojectfm.test;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;

import project.springprojectfm.factory.Factory;


public class test {
	
	public static void main(String[] args) {
		System.out.println("Student Management");

		while(true) {
			System.out.println("ProductMangement");
			System.out.println("Enter Your Choice");
			System.out.println("1.Add Product");
			System.out.println("2.Update Product");
			System.out.println("3.Fetch Product");
			System.out.println("4.fetchall Product");
			System.out.println("5.Delete Product");
			
			Scanner s1 = new Scanner(System.in);
			int value= s1.nextInt();
			Factory f1 = new Factory(value);
			
			}
	}
}
