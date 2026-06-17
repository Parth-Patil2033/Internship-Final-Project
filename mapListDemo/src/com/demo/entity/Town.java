package com.demo.entity;

public class Town {
		private String name;
		private String region;
		public Town() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Town(String name, String region) {
			super();
			this.name = name;
			this.region = region;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getRegion() {
			return region;
		}
		public void setRegion(String region) {
			this.region = region;
		}
		@Override
		public String toString() {
			return "town [name=" + name + ", region=" + region + "]";
		}
		
		
}
