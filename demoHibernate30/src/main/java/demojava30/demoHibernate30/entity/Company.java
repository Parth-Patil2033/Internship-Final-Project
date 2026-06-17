package demojava30.demoHibernate30.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Company {
	@Id
	private int regno;
	private String name;
	@OneToMany(targetEntity = Address.class)
	private List<Address> addresses;
	@OneToOne
	private Owner owner;
	@OneToMany(targetEntity = Manager.class)
	private List<Manager> managers;
	@OneToMany(targetEntity = Admin.class)
	private List<Admin> admins;
	@OneToMany(targetEntity = Employee.class)
	private List<Employee> employees;
	@OneToMany(targetEntity = Dept.class)
	private List<Dept> depts;
	@OneToMany(targetEntity = Type.class)
	private List<Type> types;
	
	
}
