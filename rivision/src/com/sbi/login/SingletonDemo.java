package com.sbi.login;

public class SingletonDemo {
	private static SingletonDemo s1=null;
	//private static SingletonDemo s1=new Singletondemo(); //eagr Loading

	private SingletonDemo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public static SingletonDemo data() {
		
		if(s1==null) {
			s1=new SingletonDemo();  //Lazy Loading
		}
		return s1;
	}
	
}
