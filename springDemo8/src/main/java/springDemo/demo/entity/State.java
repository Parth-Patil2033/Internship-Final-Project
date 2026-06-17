package springDemo.demo.entity;

public class State {
	private int sid;
	private String name;
	public State() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "State [sid=" + sid + ", name=" + name + "]";
	}

	
}
