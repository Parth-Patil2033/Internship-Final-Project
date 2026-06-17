package com.instance.operator.demo;
//Instance Operator in Java. 
public class Test {
	public static void main(String[] args) {
		Parent p1=new Child();
		Child c1=new Child();
		System.out.println(p1 instanceof Child);//child class constructor calls to the p1.		
		System.out.println(c1 instanceof Child);//child class constructor calls to the c1.
		//System.out.println(c1 instanceof Parent);//Parent does not calls the c1. It is not possible.
		
	}
}
