package springdemo.demo.entity;

import java.io.Serializable;

public class Address implements Serializable{
	private int flatno;
	private String area;
	private String city;
	private String pincode;
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Address(int flatno, String area, String city, String pincode) {
		super();
		this.flatno = flatno;
		this.area = area;
		this.city = city;
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Address [flatno=" + flatno + ", area=" + area + ", city=" + city + ", pincode=" + pincode + "]";
	}
	
	
	
}
