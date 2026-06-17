package springdemo.demo.entity;

public class Product {
	private int id;
	private float price;
	private String name;
	private String desc;
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(int id, float price, String name, String desc) {
		super();
		this.id = id;
		this.price = price;
		this.name = name;
		this.desc = desc;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", price=" + price + ", name=" + name + ", desc=" + desc + "]";
	}
	
}
