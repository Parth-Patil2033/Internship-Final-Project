package springdemo.demo.entity;

import java.util.List;

public class Dept {
	private int did;
	private String name;
	private List<Employee> employees;
	public Dept() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Employee> getEmployees() {
		return employees;
	}
	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}
	@Override
	public String toString() {
		return "Dept [did=" + did + ", name=" + name + ", employees=" + employees + "]";
	}
	
	
}
