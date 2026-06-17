package demojava30.demoHibernate30.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class PaymentMode {
	@Id
	private int pmid;
	@OneToOne
	private Cod cod;
	@OneToOne
	private Upi upi;
	@OneToOne
	private Card card;
	private Date dateofpayment;
	private boolean status;
	
}
