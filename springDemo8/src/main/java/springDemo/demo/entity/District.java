package springDemo.demo.entity;

public class District {
	private int did;
	private String name;
	public District() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "District [did=" + did + ", name=" + name + "]";
	}

	
}
