package com.classtypes.demo;

import java.io.Serializable;

public class EmployeePersistence implements Serializable{
	//Implements Serializable is Optional
	
		/**
	 * 
	 */
	private static final long serialVersionUID = 1L;  //It default id of the class. When we use serializable interface then it comes , it is default and optional.
		private int id;
		private String name;
		private String city;
		public EmployeePersistence() {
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
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		
		
}
