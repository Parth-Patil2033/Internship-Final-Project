package springDemo.demo.entity;

public class ProductReview {
	private int prId;
	private String review;

	private Product product;

	public ProductReview() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getPrId() {
		return prId;
	}

	public void setPrId(int prId) {
		this.prId = prId;
	}

	public String getReview() {
		return review;
	}

	public void setReview(String review) {
		this.review = review;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	@Override
	public String toString() {
		return "ProductReview [prId=" + prId + ", review=" + review + ", product=" + product + "]";
	}

	
}
