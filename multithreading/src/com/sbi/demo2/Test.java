package com.sbi.demo2;

public class Test {
	public static void main(String[] args) {
		P1 p1=new P1();
		P2 p2=new P2();
		P3 p3=new P3();
		
		p1.setPriority(1);
		p2.setPriority(5);
		p3.setPriority(3);
		
		System.out.println(p1.getPriority());
		System.out.println(p2.getPriority());
		System.out.println(p3.getPriority());
	}
}
