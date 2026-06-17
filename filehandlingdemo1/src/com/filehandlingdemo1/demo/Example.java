package com.filehandlingdemo1.demo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Example {
	public static void main(String[] args) throws IOException {
		File f1 = new File("pqr.bat");
		try(FileWriter f2 = new FileWriter(f1))
		{
			f2.write("Hello");
			System.out.println("Done");
		}
	}
}
