package com.filehandling.demo3;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Home implements Serializable{

	private static final long serialVersionUID = -8765108383126068272L;
	
	void display() throws ClassNotFoundException, IOException {
		File f1 = new File("pqr.txt");
		FileInputStream f2 = new FileInputStream(f1);
		ObjectInputStream o = new ObjectInputStream(f2);
			Data d1 =(Data)o.readObject();
			System.out.println(d1);
			
		}
	}
		
	

