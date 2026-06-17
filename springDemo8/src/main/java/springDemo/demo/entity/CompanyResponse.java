package springDemo.demo.entity;

import java.util.Set;

public class CompanyResponse {
	private int id;

	private Set<CustomerQuery> cQuery;

	private String msg;

	public CompanyResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Set<CustomerQuery> getcQuery() {
		return cQuery;
	}

	public void setcQuery(Set<CustomerQuery> cQuery) {
		this.cQuery = cQuery;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "CompanyResponse [id=" + id + ", cQuery=" + cQuery + ", msg=" + msg + "]";
	}

}
