package demojava4.demohibernate4.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
@Entity
public class Branch {
	@Id
	private int branchid;
	private String name;
	@OneToOne
	private Address address;
	@OneToOne
	private Manager manager;
	@OneToMany(targetEntity = Dept.class)
	private List<Dept> depts;
	public Branch() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getBranchid() {
		return branchid;
	}
	public void setBranchid(int branchid) {
		this.branchid = branchid;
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
	public Manager getManager() {
		return manager;
	}
	public void setManager(Manager manager) {
		this.manager = manager;
	}
	public List<Dept> getDepts() {
		return depts;
	}
	public void setDepts(List<Dept> depts) {
		this.depts = depts;
	}
	@Override
	public String toString() {
		return "Branch [branchid=" + branchid + ", name=" + name + ", address=" + address + ", manager=" + manager
				+ ", depts=" + depts + "]";
	}
	
	
}
