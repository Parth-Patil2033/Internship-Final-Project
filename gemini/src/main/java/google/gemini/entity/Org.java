package google.gemini.entity;

public class Org {
		private int regno;
		private String name;
		private String org_address;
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
		public String getOrg_address() {
			return org_address;
		}
		public void setOrg_address(String org_address) {
			this.org_address = org_address;
		}
		@Override
		public String toString() {
			return "Org [regno=" + regno + ", name=" + name + ", org_address=" + org_address + "]";
		}
		
		
		
}
