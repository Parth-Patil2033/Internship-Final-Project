package springDemo.demo.entity;

public class Country {
	private int cid;
	private String name;
	public Country() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Country [cid=" + cid + ", name=" + name + "]";
	}

	
}
