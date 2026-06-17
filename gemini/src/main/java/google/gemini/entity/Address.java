package google.gemini.entity;

public class Address {
		private int flatno;
		private String area;
		private String city;
		private int pincode;
		public Address() {
			super();
			// TODO Auto-generated constructor stub
		}
		public int getFlatno() {
			return flatno;
		}
		public void setFlatno(int flatno) {
			this.flatno = flatno;
		}
		public String getArea() {
			return area;
		}
		public void setArea(String area) {
			this.area = area;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		public int getPincode() {
			return pincode;
		}
		public void setPincode(int pincode) {
			this.pincode = pincode;
		}
		@Override
		public String toString() {
			return "Address [flatno=" + flatno + ", area=" + area + ", city=" + city + ", pincode=" + pincode + "]";
		}
		
		
}
