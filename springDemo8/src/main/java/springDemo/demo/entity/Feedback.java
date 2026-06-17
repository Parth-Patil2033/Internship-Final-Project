package springDemo.demo.entity;

import java.util.List;

public class Feedback {
	private int id;

	private List<CustomerQuery> cquery;

	private List<CompanyResponse> cResponse;

	public Feedback() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<CustomerQuery> getCquery() {
		return cquery;
	}

	public void setCquery(List<CustomerQuery> cquery) {
		this.cquery = cquery;
	}

	public List<CompanyResponse> getcResponse() {
		return cResponse;
	}

	public void setcResponse(List<CompanyResponse> cResponse) {
		this.cResponse = cResponse;
	}

	@Override
	public String toString() {
		return "Feedback [id=" + id + ", cquery=" + cquery + ", cResponse=" + cResponse + "]";
	}

	
}
