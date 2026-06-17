package demojava30.demoHibernate30.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Dept {
	@Id
	private int did;
	private String name;
	@OneToOne
	private Manager manager;
	@OneToMany
	private List<Employee> employees;
	@OneToOne
	private Admin admin;
	
}
