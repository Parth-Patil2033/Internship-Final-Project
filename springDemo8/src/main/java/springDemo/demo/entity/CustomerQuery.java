package springDemo.demo.entity;

public class CustomerQuery {
	private int id;

	private ShippingDetails shippingdetails;

	private Invoice invoice;

	public CustomerQuery() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public ShippingDetails getShippingdetails() {
		return shippingdetails;
	}

	public void setShippingdetails(ShippingDetails shippingdetails) {
		this.shippingdetails = shippingdetails;
	}

	public Invoice getInvoice() {
		return invoice;
	}

	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}

	@Override
	public String toString() {
		return "CustomerQuery [id=" + id + ", shippingdetails=" + shippingdetails + ", invoice=" + invoice + "]";
	}

}
