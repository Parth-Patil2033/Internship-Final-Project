package com.amazon.demo1;

public class Child extends Parent {
		
		//here is a by default super() keyword is present ,which calls the parent class default constructor.
		public Child() {
			super(10);
			System.out.println("Child Class constructor");
		}
		//here is a by default super() keyword is present.
		public Child(int x) {
			this();
			System.out.println("Child Class Parameterized Constructor");
		}
}
