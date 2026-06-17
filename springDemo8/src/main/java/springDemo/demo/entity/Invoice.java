package springDemo.demo.entity;

import java.util.List;

import java.util.Set;

public class Invoice {
	private int iid;

	private List<Product> products;

	private PaymentMode paymentmode;

	private Set<ShippingDetails> shippingDetails;

	private Tracking tracking;

	public Invoice() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getIid() {
		return iid;
	}

	public void setIid(int iid) {
		this.iid = iid;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	public PaymentMode getPaymentmode() {
		return paymentmode;
	}

	public void setPaymentmode(PaymentMode paymentmode) {
		this.paymentmode = paymentmode;
	}

	public Set<ShippingDetails> getShippingDetails() {
		return shippingDetails;
	}

	public void setShippingDetails(Set<ShippingDetails> shippingDetails) {
		this.shippingDetails = shippingDetails;
	}

	public Tracking getTracking() {
		return tracking;
	}

	public void setTracking(Tracking tracking) {
		this.tracking = tracking;
	}

	@Override
	public String toString() {
		return "Invoice [iid=" + iid + ", products=" + products + ", paymentmode=" + paymentmode + ", shippingDetails="
				+ shippingDetails + ", tracking=" + tracking + "]";
	}

	
}
