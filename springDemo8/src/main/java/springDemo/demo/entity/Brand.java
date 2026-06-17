package springDemo.demo.entity;

import java.util.List;

public class Brand {
	private int bId;
	private String name;

	private List<Product> products;

	private Category category;

	private List<SubCategory> subcategories;

	public Brand() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getbId() {
		return bId;
	}

	public void setbId(int bId) {
		this.bId = bId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public List<SubCategory> getSubcategories() {
		return subcategories;
	}

	public void setSubcategories(List<SubCategory> subcategories) {
		this.subcategories = subcategories;
	}

	@Override
	public String toString() {
		return "Brand [bId=" + bId + ", name=" + name + ", products=" + products + ", category=" + category
				+ ", subcategories=" + subcategories + "]";
	}

	
	
}
