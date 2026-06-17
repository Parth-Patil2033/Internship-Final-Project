package com.treeset.example1;

public class Student implements Comparable<Student> {
	private int id;
	private String name;
	private String dep;
	private float per;
	public Student() {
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
	public String getDep() {
		return dep;
	}
	public void setDep(String dep) {
		this.dep = dep;
	}
	public float getPer() {
		return per;
	}
	public void setPer(float per) {
		this.per = per;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", dep=" + dep + ", per=" + per + "]";
	}
	@Override
	public int compareTo(Student o) {
		 int idCompare = Integer.compare(this.id, o.id);
		    if (idCompare != 0) {
		        return idCompare;
	}
		    return this.name.compareTo(o.name);
	}
	
}
