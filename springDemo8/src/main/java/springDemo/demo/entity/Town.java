package springDemo.demo.entity;

public class Town {
	private int tid;
	private String name;
	public Town() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getTid() {
		return tid;
	}
	public void setTid(int tid) {
		this.tid = tid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Town [tid=" + tid + ", name=" + name + "]";
	}

	
}
