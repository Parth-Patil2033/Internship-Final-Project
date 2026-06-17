package com.filehandlingdemo1.demo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Data {
	public static void main(String[] args) throws IOException {
		File f1 = new File("abc.txt");
		try(FileWriter f2 = new FileWriter(f1))
		{
			f2.write("Hello, Welcome to satara");
			System.out.println("Done");
			System.out.println(f1.getAbsolutePath());//It gives the Location of the File
			
//			f2.close();
//			f1.delete();//IF we want to delete the file then we need to close(); the file First.
//			System.out.println("File deleted");
		}
	}
}
