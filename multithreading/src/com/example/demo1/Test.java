package com.example.demo1;

public class Test {
	public static void main(String[] args) {
		Data d1=new Data();
		d1.start(); //It is default method in the Thread which calls to the run().
		d1.demo();
	}
}
