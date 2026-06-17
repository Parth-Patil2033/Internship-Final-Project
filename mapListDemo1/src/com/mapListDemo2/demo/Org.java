package com.mapListDemo2.demo;

import java.util.List;

public class Org {
	private int regNo;
	private String name;
	private List<Address> addresses;
	private CEO ceo;
	private List<Dept> depts;
	public Org() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Org(int regNo, String name, List<Address> addresses, CEO ceo, List<Dept> depts) {
		super();
		this.regNo = regNo;
		this.name = name;
		this.addresses = addresses;
		this.ceo = ceo;
		this.depts = depts;
	}

	public int getRegNo() {
		return regNo;
	}
	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Address> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<Address> addresses) {
		this.addresses = addresses;
	}
	public CEO getCeo() {
		return ceo;
	}
	public void setCeo(CEO ceo) {
		this.ceo = ceo;
	}
	
	public List<Dept> getDepts() {
		return depts;
	}

	public void setDepts(List<Dept> depts) {
		this.depts = depts;
	}

	@Override
	public String toString() {
		return "Org [regNo=" + regNo + ", name=" + name + ", addresses=" + addresses + ", ceo=" + ceo + ", depts="
				+ depts + "]";
	}

}
