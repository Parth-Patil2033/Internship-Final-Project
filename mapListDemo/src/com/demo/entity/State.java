package com.demo.entity;

import java.util.List;

public class State {
	private String name;
	private String region;
	private List<District> list;
	public State() {
		super();
		// TODO Auto-generated constructor stub
	}
	public State(String name, String region, List<District> list) {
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
	public List<District> getList() {
		return list;
	}
	public void setList(List<District> list) {
		this.list = list;
	}
	@Override
	public String toString() {
		return "State [name=" + name + ", region=" + region + ", list=" + list + "]";
	}
	
	
}
