package com.sbi.register;

public class Student {
	private int rollno;
	private String name;
	private String city;
	private String dept;
	private String mailid;
	private float per;
	
	public void getData(int rollno,String name,String city, String dept,String mailid,float per)
	{
		this.rollno=rollno;
		this.name=name;
		this.city=city;
		this.dept=dept;
		this.mailid=mailid;
		this.per=per;
	}
	
	public void display()
	{
		System.out.println("Roll No.:"+rollno);
		System.out.println("Name is:"+name);
		System.out.println("City is :"+city);
		System.out.println("Department is :"+dept);
		System.out.println("Email id :"+mailid);
		System.out.println("Percentage is:"+per);
	}
	
}
