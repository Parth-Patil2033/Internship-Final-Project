package demojava30.demoHibernate30.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Manager {
	@Id
	private int id;
	private String name;
	private String adhar;
	private String panno;
	private String mailid;
	private String experience;
	private float salary;
	private Date dob;
	private Date doj;
	private String mobileno;
	@ManyToOne
	private Company company;
	@OneToOne
	private Dept dept;
	@OneToMany(targetEntity = Address.class)
	private List<Address> addresses;
	@OneToMany
	private List<Employee> employees;
	
}
