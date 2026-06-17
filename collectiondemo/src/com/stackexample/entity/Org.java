package com.stackexample.entity;

public class Org {
	private String name;
	private int regno;
	private Address address;
	public Org() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRegno() {
		return regno;
	}
	public void setRegno(int regno) {
		this.regno = regno;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Org [name=" + name + ", regno=" + regno + ", address=" + address + "]";
	}
	
	
}
