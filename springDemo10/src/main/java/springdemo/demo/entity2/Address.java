package springdemo.demo.entity2;

public class Address {
	private int flatno;
	private String area;
	private String city;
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

	@Override
	public String toString() {
		return "Address [flatno=" + flatno + ", area=" + area + ", city=" + city + "]";
	}
	
	
	
}
