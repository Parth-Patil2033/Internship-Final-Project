package com.sbi.demo;

public class TestDemo {
	public static void main(String[] args) {
		P1 p1=new P1();
		P2 p2=new P2();
		//we can set priority between 1-10.
		p1.setPriority(1);
		
		System.out.println(p1.getPriority());
		System.out.println(p2.getPriority());
		
		System.out.println(P1.MIN_PRIORITY);//1
		System.out.println(P1.NORM_PRIORITY);//5
		System.out.println(P1.MAX_PRIORITY);//10
	}
}
