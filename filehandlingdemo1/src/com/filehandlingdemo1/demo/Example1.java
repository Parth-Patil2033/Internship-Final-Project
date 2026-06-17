package com.filehandlingdemo1.demo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Example1 {
	public static void main(String[] args) throws FileNotFoundException {
		File f1 = new File("main.txt");
		
		try(PrintWriter pw = new PrintWriter(f1))
		{
			pw.append("Pune");
			pw.print("Hello World");
			pw.append("Satara");
			System.out.println("Done");
		}
	}
}
