package springDemo.demo.entity;

import java.util.List;

public class Category {
		private int cid;
		private String name;
	
		private List<SubCategory> subcategories;
	
		private List<Product> products;
	
		private List<Brand> brands;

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

		public List<SubCategory> getSubcategories() {
			return subcategories;
		}

		public void setSubcategories(List<SubCategory> subcategories) {
			this.subcategories = subcategories;
		}

		public List<Product> getProducts() {
			return products;
		}

		public void setProducts(List<Product> products) {
			this.products = products;
		}

		public List<Brand> getBrands() {
			return brands;
		}

		public void setBrands(List<Brand> brands) {
			this.brands = brands;
		}

		@Override
		public String toString() {
			return "Category [cid=" + cid + ", name=" + name + ", subcategories=" + subcategories + ", products="
					+ products + ", brands=" + brands + "]";
		}
	
		
}
