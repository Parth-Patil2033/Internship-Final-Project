package springDemo.demo.entity;

public class Address {
		private int flatno;
		private String area;
	
		private Town town;
	
		private Taluka taluka;
	
		private District district;
	
		private State state;
	
		private Country country;
	
		private int pincode;
	
		public Address() {
			super();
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

		public Town getTown() {
			return town;
		}

		public void setTown(Town town) {
			this.town = town;
		}

		public Taluka getTaluka() {
			return taluka;
		}

		public void setTaluka(Taluka taluka) {
			this.taluka = taluka;
		}

		public District getDistrict() {
			return district;
		}

		public void setDistrict(District district) {
			this.district = district;
		}

		public State getState() {
			return state;
		}

		public void setState(State state) {
			this.state = state;
		}

		public Country getCountry() {
			return country;
		}

		public void setCountry(Country country) {
			this.country = country;
		}

		public int getPincode() {
			return pincode;
		}

		public void setPincode(int pincode) {
			this.pincode = pincode;
		}

		@Override
		public String toString() {
			return "Address [flatno=" + flatno + ", area=" + area + ", town=" + town + ", taluka=" + taluka
					+ ", district=" + district + ", state=" + state + ", country=" + country + ", pincode=" + pincode
					+ "]";
		}
		
		
}
