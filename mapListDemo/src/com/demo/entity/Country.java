package com.demo.entity;

import java.util.List;

public class Country {
	private String name;
	private String region;
	private List<State> list;
	public Country() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Country(String name, String region, List<State> list) {
		super();
		this.name = name;
		this.region = region;
		this.list = list;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public List<State> getList() {
		return list;
	}
	public void setList(List<State> list) {
		this.list = list;
	}
	@Override
	public String toString() {
		return "Country [name=" + name + ", region=" + region + ", list=" + list + "]";
	}
	
	
}
