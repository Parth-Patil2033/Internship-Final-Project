package com.example.entity;

public class Dept {
	private int deptid;
	private String name;
	private String building;
	public Dept() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getDeptid() {
		return deptid;
	}
	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBuilding() {
		return building;
	}
	public void setBuilding(String building) {
		this.building = building;
	}
	@Override
	public String toString() {
		return "Dept [deptid=" + deptid + ", name=" + name + ", building=" + building + "]";
	}
	
	
	
}
