package com.example.demo;

import com.example.demo.Data.client;

public class Test {
	public static void main(String[] args) {
		Data d1=new Data();
		//for creating object of inner client class we use data class object.
		client c1 = d1.new client();
		c1.display();
	}
}
