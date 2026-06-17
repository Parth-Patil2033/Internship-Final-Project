package demojava30.demoHibernate30.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
@Entity
public class Cod {
	@Id
	private int cid;
	private float amount;
	@OneToOne
	private User user;
	
}
