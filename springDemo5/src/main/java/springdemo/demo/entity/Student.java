package springdemo.demo.entity;

public class Student {
	private int id;
	private String name;
	private String city;
	private float per;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int id, String name, String city, float per) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.per = per;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", city=" + city + ", per=" + per + "]";
	}
	
	
}
