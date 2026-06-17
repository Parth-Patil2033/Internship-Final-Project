package com.mapListDemo1.demo;

import java.util.List;

public class College {
		private int regNo;
		private String Name;
		private List<Dept> depts;
		public College() {
			super();
			// TODO Auto-generated constructor stub
		}
		public College(int regNo, String name, List<Dept> depts) {
			super();
			this.regNo = regNo;
			Name = name;
			this.depts = depts;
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
		public List<Dept> getDepts() {
			return depts;
		}
		public void setDepts(List<Dept> depts) {
			this.depts = depts;
		}
		@Override
		public String toString() {
			return "College [regNo=" + regNo + ", Name=" + Name + ", depts=" + depts + "]";
		}
		
		
}
