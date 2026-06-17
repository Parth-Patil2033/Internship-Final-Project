package springDemo.demo.entity;

import java.util.Set;

public class ShippingDetails {
	private int sid;

	private Set<User> user;

	public ShippingDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public Set<User> getUser() {
		return user;
	}

	public void setUser(Set<User> user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "ShippingDetails [sid=" + sid + ", user=" + user + "]";
	}

	
}
