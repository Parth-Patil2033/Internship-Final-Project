package com.interfacedemo.example;

import com.example.collectiondemo4.Demo;

public interface P1 {
	int a=50;
	void add();
	default void Demo() {
		System.out.println("Hello");
	}
}
