package com.amazon.data;

public class Child extends Parent{
	//composition
	
	Parent p1 = new Parent();
	void display()
	{
		p1.setId(101);
	}

}

//If Parent class constructor or Parent class Default constructor is not accessible to child then inheritance is not possible