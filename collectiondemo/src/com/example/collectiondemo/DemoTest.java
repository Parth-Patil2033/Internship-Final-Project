package com.example.collectiondemo;

import java.util.ArrayList;
import java.util.Collection;

public class DemoTest {
	public static void main(String[] args) {
		Iterable i1 = new ArrayList();
		Collection con=new ArrayList();
		con.add(10);
		con.add(20);
		con.add(true);
		con.add(false);
		con.add("Max");
		//The collect work as a object array & It is Auto Growing.
		System.out.println(con);
		//There are Five ways for collection
		//Normal
		//Iterable
		//ListIterator
		//for loop
		//foreach loop
	}
}
