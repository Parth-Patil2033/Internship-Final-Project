package com.filehandling.demo3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Data implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8765108383126068272L;
	
	
	public void demo() throws IOException {
		Data d1 = new Data();
		File f1 = new File("pqr.txt");
		
		FileOutputStream f2 = new FileOutputStream(f1);
		try(ObjectOutputStream o = new ObjectOutputStream(f2)){
			o.writeObject(d1);
		}
		
	}
	
	public void abc()
	{
		System.out.println("Hello");
	}
}
