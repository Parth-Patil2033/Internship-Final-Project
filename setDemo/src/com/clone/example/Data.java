package com.clone.example;

public class Data implements Cloneable {
		private int id;
		private int name;
			
		public Data() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Data(int id, int name) {
			super();
			this.id = id;
			this.name = name;
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public int getName() {
			return name;
		}

		public void setName(int name) {
			this.name = name;
		}
		@Override
		public Object clone() throws CloneNotSupportedException {
			return super.clone();
			
		}
}
