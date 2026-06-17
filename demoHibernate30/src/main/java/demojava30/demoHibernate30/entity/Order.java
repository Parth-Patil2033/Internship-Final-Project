package demojava30.demoHibernate30.entity;

import java.util.List;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Entity
public class Order {
	@Id
	private int oid;
	private String name;
	@OneToMany(targetEntity = Product.class)
	private List<Product> products;
	@ManyToOne
	private PaymentMode paymentmode;
	@ManyToMany(targetEntity = ShippingDetails.class)
	private Set ShippingDetails;
	@ManyToMany(targetEntity =Invoice.class)
	private Set invoice;
	@ManyToMany(targetEntity = Tracking.class)
	private Set Tracking;
	

}
