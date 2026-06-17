package springdemo.demo.entity;

import java.util.Set;

public class Category {
	private int cid;
	private String name;
	private Set<Product> products;
	public Category() {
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
	public Set<Product> getProducts() {
		return products;
	}
	public void setProducts(Set<Product> products) {
		this.products = products;
	}
	@Override
	public String toString() {
		return "Category [cid=" + cid + ", name=" + name + ", products=" + products + "]";
	}
	
	
}
