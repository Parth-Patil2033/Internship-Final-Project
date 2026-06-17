package demojava4.demohibernate4.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
@Entity
public class Manager {
	@Id
	private int id;
	private String name;
	@OneToOne
	private Address address;
	@OneToMany(targetEntity = Dept.class)
	private List<Dept> depts;
	public Manager() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public List<Dept> getDepts() {
		return depts;
	}
	public void setDepts(List<Dept> depts) {
		this.depts = depts;
	}
	@Override
	public String toString() {
		return "Manager [id=" + id + ", name=" + name + ", address=" + address + ", depts=" + depts + "]";
	}
	
	
}
