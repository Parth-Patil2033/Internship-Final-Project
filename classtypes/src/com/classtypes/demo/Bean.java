package com.classtypes.demo;

import java.io.Serializable;

public class Bean implements Serializable{
	//In the Bean class Serializable is mandatory and also default constructor is mandatory.
	private int id;
	private String name;
	private String city;
	public Bean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	
}
