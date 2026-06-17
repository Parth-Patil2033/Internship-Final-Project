package springDemo.demo.entity;

public class Cod {
	private int cid;

	private float amount;

	private User user;

	public Cod() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public float getAmount() {
		return amount;
	}

	public void setAmount(float amount) {
		this.amount = amount;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Cod [cid=" + cid + ", amount=" + amount + ", user=" + user + "]";
	}

	
}
