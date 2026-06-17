package com.example.demo;
//Using Finally Block

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Demo {
	public static void main(String[] args) throws IOException {
		File f1=new File("C:\\Users\\Parth\\eclipse-workspace\\exceptiondemo\\src\\com\\example\\demo\\Demo.java");
		FileInputStream f2=f2=new FileInputStream(f1);;
		
		try {
			//open
			f2.read();
			//open
			Scanner s1=new Scanner(System.in);
			
			System.out.println("Enter Id of Employee: ");
			int id=s1.nextInt(); //exception occurs
			
		}
		
		catch(Exception e) {
			System.out.println("Error in code");
		}
		finally {
			f2.close();
			System.out.println("File Closed");
		}
	}

}
