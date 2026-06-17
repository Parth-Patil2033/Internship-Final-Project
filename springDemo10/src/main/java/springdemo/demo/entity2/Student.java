package springdemo.demo.entity2;

public class Student {
	private int rollno;
	private String name;
	private String dept;
	private Address address;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int rollno, String name, String dept, Address address) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.dept = dept;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", dept=" + dept + ", address=" + address + "]";
	}
	
	
}
