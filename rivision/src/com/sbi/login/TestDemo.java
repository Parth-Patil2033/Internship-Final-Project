package com.sbi.login;

public class TestDemo {
	public static void main(String[] args) {
		SingletonDemo s1=SingletonDemo.data();
		SingletonDemo s2=SingletonDemo.data();
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
	}
	
}
