package com.filehandling.demo;

import java.io.File;
import java.io.IOException;

public class Test {
	public static void main(String[] args) throws IOException {
		  File f1 = new File("parth.txt");
		  if(!f1.exists())
		  {
			  f1.createNewFile();
			  System.out.println("File created");
		  }
		  else {
			System.out.println("File is already there");
		}
	}
}
