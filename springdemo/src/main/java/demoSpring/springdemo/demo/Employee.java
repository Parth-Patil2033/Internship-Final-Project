package demoSpring.springdemo.demo;

public class Employee {
		private int id;
		private String name;
		private Address address;
		//Whenever we create a reference of any class and pass to the constructor it is known as Dependency constructor injection.
		public Employee(Address address) {
			super();
			this.address = address;
		}
		
		
		//And then it this set using setter then it is known as a setter injection.
		public void setAddress(Address address) {
			this.address = address;
		}
		
		
		
		
}
