package com.filehandling.demo;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestDemo {
	public static void main(String[] args) throws IOException {
		File f1 = new File("parth.txt");
		FileOutputStream f2 = new FileOutputStream(f1);
		f2.write(143);
		f2.write(12);
		f2.close();
		System.out.println("Hello file execution Done");
		File fi = new File("ABC.txt");
		fi.createNewFile();

		File fi1 = new File("PQR.txt");
		fi1.createNewFile();
	}
}
