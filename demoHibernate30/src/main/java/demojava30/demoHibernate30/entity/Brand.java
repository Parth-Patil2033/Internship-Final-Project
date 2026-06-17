package demojava30.demoHibernate30.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
@Entity
public class Brand {
	@Id
		private int bid;
		private String name;
		@OneToMany(targetEntity = Product.class)
		private List<Product> products;
		@OneToMany(targetEntity = Category.class)
		private Category category;
		@OneToMany(targetEntity = SubCategory.class)
		private List<SubCategory> subCategories;
		public Brand() {
			super();
			// TODO Auto-generated constructor stub
		}
		public int getBid() {
			return bid;
		}
		public void setBid(int bid) {
			this.bid = bid;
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
		public List<SubCategory> getSubCategories() {
			return subCategories;
		}
		public void setSubCategories(List<SubCategory> subCategories) {
			this.subCategories = subCategories;
		}
		@Override
		public String toString() {
			return "Brand [bid=" + bid + ", name=" + name + ", products=" + products + ", category=" + category
					+ ", subCategories=" + subCategories + "]";
		}
		
		
}
