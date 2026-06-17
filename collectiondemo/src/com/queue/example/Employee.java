package com.queue.example;

public class Employee implements Comparable<Employee>{
		private int id;
		private String name;
		private String dept;
		private String city;
		public Employee() {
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
		public String getDept() {
			return dept;
		}
		public void setDept(String dept) {
			this.dept = dept;
		}      
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		@Override
		public String toString() {
			return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", city=" + city + "]";
		}
		@Override
		public int compareTo(Employee o) {
			// TODO Auto-generated method stub
			return 0;
		}
		
		
}
