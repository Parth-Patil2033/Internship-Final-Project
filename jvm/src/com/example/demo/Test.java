package com.example.demo;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Iterator;

public class Test {
	public static void main(String[] args) throws ClassNotFoundException {
		Class c1 = Class.forName("com.example.demo.Employee");
		System.out.println(c1.getName());
		System.out.println(c1.getPackageName());
		System.out.println(c1.getTypeName());
		System.out.println(c1.getMethods());
		System.out.println(c1.getModifiers());
		
		Method method[]=c1.getDeclaredMethods();
		for(int i =0; i<method.length;i++) {
			 System.out.println(method[i]);
		}
		
		Constructor constructor[]=c1.getDeclaredConstructors();
		
		for(int i=0;i<constructor.length;i++) {
			System.out.println(constructor[i]);
		}
		
	}

}
