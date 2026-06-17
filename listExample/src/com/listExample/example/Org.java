package com.listExample.example;

import java.util.List;

public class Org {
		private int regNo;
		private String Name;
		private List<Employee> list;
		public Org() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Org(int regNo, String name, List<Employee> list) {
			super();
			this.regNo = regNo;
			Name = name;
			this.list = list;
		}
		public int getRegNo() {
			return regNo;
		}
		public void setRegNo(int regNo) {
			this.regNo = regNo;
		}
		public String getName() {
			return Name;
		}
		public void setName(String name) {
			Name = name;
		}
		public List<Employee> getList() {
			return list;
		}
		public void setList(List<Employee> list) {
			this.list = list;
		}
		@Override
		public String toString() {
			return "Org [regNo=" + regNo + ", Name=" + Name + ", list=" + list + "]";
		}
		
		
}
