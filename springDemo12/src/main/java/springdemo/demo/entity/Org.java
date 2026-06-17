package springdemo.demo.entity;

import java.util.List;

public class Org {
		private int regno;
		private String name;
		private List<Address> addresses;
		private List<Dept> depts;
		private CEO ceo;
		public Org() {
			super();
			// TODO Auto-generated constructor stub
		}
		public int getRegno() {
			return regno;
		}
		public void setRegno(int regno) {
			this.regno = regno;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public List<Address> getAddresses() {
			return addresses;
		}
		public void setAddresses(List<Address> addresses) {
			this.addresses = addresses;
		}
		public List<Dept> getDepts() {
			return depts;
		}
		public void setDepts(List<Dept> depts) {
			this.depts = depts;
		}
		public CEO getCeo() {
			return ceo;
		}
		public void setCeo(CEO ceo) {
			this.ceo = ceo;
		}
		@Override
		public String toString() {
			return "Org [regno=" + regno + ", name=" + name + ", addresses=" + addresses + ", depts=" + depts + ", ceo="
					+ ceo + "]";
		}
		
		
		
}
