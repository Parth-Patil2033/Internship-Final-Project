package com.filehandling.demo4;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Data implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9222618713166906250L;
	
	void display() throws IOException {
	
	Data d1 = new Data();
	File f1 =new File("abc.txt");
	
	FileOutputStream f2 = new FileOutputStream(f1);
	ObjectOutputStream o = new ObjectOutputStream(f2);
	o.writeObject(d1);
	
	}
 	

}
