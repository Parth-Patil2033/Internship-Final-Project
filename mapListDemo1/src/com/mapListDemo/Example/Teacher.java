package com.mapListDemo.Example;

import java.util.List;

public class Teacher {
	private int id;
	private String name;
	private int salary;
	private List<Subject> subjects;
	public Teacher() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Teacher(int id, String name, int salary, List<Subject> subjects) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.subjects = subjects;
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
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public List<Subject> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<Subject> subjects) {
		this.subjects = subjects;
	}
	@Override
	public String toString() {
		return "Teacher [id=" + id + ", name=" + name + ", salary=" + salary + ", subjects=" + subjects + "]";
	}
	
	
	
}
