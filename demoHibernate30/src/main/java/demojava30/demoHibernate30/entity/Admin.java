package demojava30.demoHibernate30.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
@Entity
public class Admin {
	@Id
	private int id;
	private String name;
	private String adhar;
	private String panno;
	private String mailid;
	private Date dob;
	private String mobileno;
	private Date doj;
	private String experience;
	@OneToMany(targetEntity = Address.class)
	private List<Address> addresses;
	@OneToOne
	private Company company;
	@OneToOne
	private Dept dept;
	@OneToOne
	private Role role;
	
	
}
