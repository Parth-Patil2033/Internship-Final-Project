package com.filehandling.demo4;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Demo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9222618713166906250L;
	void getData() throws ClassNotFoundException, IOException {
		File f1 = new File("abc.txt");
		FileInputStream f2 = new FileInputStream(f1);
		ObjectInputStream o = new ObjectInputStream(f2);
		Data d1 = (Data)o.readObject();
		
		System.out.println("Object is generated");
	}

}
