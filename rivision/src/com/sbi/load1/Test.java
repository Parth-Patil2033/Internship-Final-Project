package com.sbi.load1;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Test {
	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
//Accessing data 		
		Constructor<Data> c1=Data.class.getDeclaredConstructor();
		Data d1 =c1.newInstance();
		d1.demo();
	}
}
