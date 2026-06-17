package springDemo.demo.entity;

import java.util.List;

public class SubCategory {
		private int sid;
		private String name;
	
		private List<Product> products;
	
		private List<Brand> brands;

		public SubCategory() {
			super();
			// TODO Auto-generated constructor stub
		}

		public int getSid() {
			return sid;
		}

		public void setSid(int sid) {
			this.sid = sid;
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

		public List<Brand> getBrands() {
			return brands;
		}

		public void setBrands(List<Brand> brands) {
			this.brands = brands;
		}

		@Override
		public String toString() {
			return "SubCategory [sid=" + sid + ", name=" + name + ", products=" + products + ", brands=" + brands + "]";
		}
	
		
}
