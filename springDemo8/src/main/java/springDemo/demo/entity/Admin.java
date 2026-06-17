package springDemo.demo.entity;

import java.util.Date;
import java.util.List;

public class Admin {
		private int id;
		private String name;
		private String adhar;
		private String panno;
		private String mailid;
		private Date dob;
		private Date doj;
		private String experience;
		private String mobileNo;
	
		private List<Address> address;
	
		private Company company;
		private Dept dept;
		private Role role;
	
		public Admin() {
			super();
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

		public String getAdhar() {
			return adhar;
		}

		public void setAdhar(String adhar) {
			this.adhar = adhar;
		}

		public String getPanno() {
			return panno;
		}

		public void setPanno(String panno) {
			this.panno = panno;
		}

		public String getMailid() {
			return mailid;
		}

		public void setMailid(String mailid) {
			this.mailid = mailid;
		}

		public Date getDob() {
			return dob;
		}

		public void setDob(Date dob) {
			this.dob = dob;
		}

		public Date getDoj() {
			return doj;
		}

		public void setDoj(Date doj) {
			this.doj = doj;
		}

		public String getExperience() {
			return experience;
		}

		public void setExperience(String experience) {
			this.experience = experience;
		}

		public String getMobileNo() {
			return mobileNo;
		}

		public void setMobileNo(String mobileNo) {
			this.mobileNo = mobileNo;
		}

		public List<Address> getAddress() {
			return address;
		}

		public void setAddress(List<Address> address) {
			this.address = address;
		}

		public Company getCompany() {
			return company;
		}

		public void setCompany(Company company) {
			this.company = company;
		}

		public Dept getDept() {
			return dept;
		}

		public void setDept(Dept dept) {
			this.dept = dept;
		}

		public Role getRole() {
			return role;
		}

		public void setRole(Role role) {
			this.role = role;
		}

		@Override
		public String toString() {
			return "Admin [id=" + id + ", name=" + name + ", adhar=" + adhar + ", panno=" + panno + ", mailid=" + mailid
					+ ", dob=" + dob + ", doj=" + doj + ", experience=" + experience + ", mobileNo=" + mobileNo
					+ ", address=" + address + ", company=" + company + ", dept=" + dept + ", role=" + role + "]";
		}
		
		
}
