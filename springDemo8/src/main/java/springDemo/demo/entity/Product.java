package springDemo.demo.entity;

import java.util.List;

public class Product {
	private int pId;
	private String name;

	private List<Brand> brand;

	private float price;

	private Category category;

	private List<ProductReview> productreview;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getpId() {
		return pId;
	}

	public void setpId(int pId) {
		this.pId = pId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Brand> getBrand() {
		return brand;
	}

	public void setBrand(List<Brand> brand) {
		this.brand = brand;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public List<ProductReview> getProductreview() {
		return productreview;
	}

	public void setProductreview(List<ProductReview> productreview) {
		this.productreview = productreview;
	}

	@Override
	public String toString() {
		return "Product [pId=" + pId + ", name=" + name + ", brand=" + brand + ", price=" + price + ", category="
				+ category + ", productreview=" + productreview + "]";
	}

	
}
