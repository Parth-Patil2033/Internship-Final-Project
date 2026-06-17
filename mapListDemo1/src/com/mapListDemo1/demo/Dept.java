package com.mapListDemo1.demo;

import java.util.List;

public class Dept {
	private int did;
	private String dName;
	private List<Student> students;
	public Dept() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Dept(int did, String dName, List<Student> students) {
		super();
		this.did = did;
		this.dName = dName;
		this.students = students;
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getdName() {
		return dName;
	}
	public void setdName(String dName) {
		this.dName = dName;
	}
	public List<Student> getStudents() {
		return students;
	}
	public void setStudents(List<Student> students) {
		this.students = students;
	}
	@Override
	public String toString() {
		return "Dept [did=" + did + ", dName=" + dName + ", students=" + students + "]";
	}
	
	
}
