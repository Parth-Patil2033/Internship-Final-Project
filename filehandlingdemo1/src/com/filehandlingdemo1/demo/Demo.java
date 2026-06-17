package com.filehandlingdemo1.demo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Demo {
	public static void main(String[] args) throws FileNotFoundException {
		File f1 = new File("abc.txt");
		FileReader f2 = new FileReader(f1);
		System.out.println(f1.canRead());
	}
}
