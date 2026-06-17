package demojava1.demohibernate1.entity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="tblStudent1")
public class Student {
	@Id
	@Column(name="id")
	private int id; 
	@Column(name="name")
	private String name;
	@Column(name="city")
	private String city;
	@Column(name="dept")
	private String dept;
	@Column(name="percentage")
	private float percentage;
	@Column(name="mobileno")
	private String mobileno;
	@Column(name="adhar")
	private String adhar;
	@Column(name="mailid")
	private String mailid;
	public Student() {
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public float getPercentage() {
		return percentage;
	}
	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}
	public String getMobileno() {
		return mobileno;
	}
	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}
	public String getAdhar() {
		return adhar;
	}
	public void setAdhar(String adhar) {
		this.adhar = adhar;
	}
	public String getMailid() {
		return mailid;
	}
	public void setMailid(String mailid) {
		this.mailid = mailid;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", city=" + city + ", dept=" + dept + ", percentage="
				+ percentage + ", mobileno=" + mobileno + ", adhar=" + adhar + ", mailid=" + mailid + "]";
	}
	
	
	
}
