package demojava4.demohibernate4.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Company {
	@Id
	private int regNo;
	private String name;
	@OneToMany(targetEntity = Branch.class)
	private List<Branch> branches;
	@OneToMany(targetEntity = Address.class)
	private List<Address> addresses;
	@OneToOne
	private Owner owner;
	public Company() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getRegNo() {
		return regNo;
	}
	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Branch> getBranches() {
		return branches;
	}
	public void setBranches(List<Branch> branches) {
		this.branches = branches;
	}
	public List<Address> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<Address> addresses) {
		this.addresses = addresses;
	}
	public Owner getOwner() {
		return owner;
	}
	public void setOwner(Owner owner) {
		this.owner = owner;
	}
	@Override
	public String toString() {
		return "Company [regNo=" + regNo + ", name=" + name + ", branches=" + branches + ", addresses=" + addresses
				+ ", owner=" + owner + "]";
	}
	
	
}
