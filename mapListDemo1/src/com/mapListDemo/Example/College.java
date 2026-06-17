package com.mapListDemo.Example;

import java.util.List;

public class College {
	private int regNo;
	private String name;
	private University university;
	private List<Dept> depts;
	private Principal principal;
	public College() {
		super();
		// TODO Auto-generated constructor stub
	}
	public College(int regNo, String name, University university, List<Dept> depts, Principal principal) {
		super();
		this.regNo = regNo;
		this.name = name;
		this.university = university;
		this.depts = depts;
		this.principal = principal;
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
	public University getUniversity() {
		return university;
	}
	public void setUniversity(University university) {
		this.university = university;
	}
	public List<Dept> getDepts() {
		return depts;
	}
	public void setDepts(List<Dept> depts) {
		this.depts = depts;
	}
	public Principal getPrincipal() {
		return principal;
	}
	public void setPrincipal(Principal principal) {
		this.principal = principal;
	}
	@Override
	public String toString() {
		return "College [regNo=" + regNo + ", name=" + name + ", university=" + university + ", depts=" + depts
				+ ", principal=" + principal + "]";
	}
	
	
	
}
