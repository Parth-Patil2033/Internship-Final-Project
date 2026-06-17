package google.gemini.test;

import java.util.Scanner;

import google.gemini.serviceimple.CreateServiceImple;

public class Test {
	public static void main(String[] args) {
		System.out.println("Enter Your Chice");
		System.out.println("1.Add Employee");
		System.out.println("2.Remove Employee");
		System.out.println("3.Fetch Emplyee");
		System.out.println("4.Remove All Employee");
		
		Scanner s1 = new Scanner(System.in);
		int x=s1.nextInt();
		CreateServiceImple c1 = new CreateServiceImple();
		switch (x) {
		case 1:{
			c1.addEmployee();
			break;
		}
		case 2:{
			c1.removeEmployee();
		}
		case 3:{
			c1.fetchEmployee();
		}
		case 4:{
			c1.removeAll();
		}
		default:
			break;
		}
	}
}
