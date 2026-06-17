package springDemo.demo.entity;

import java.util.List;

public class Dept {
		private int did;
		private String name;
	
		private Manager manager;
	
		private List<Employee> employees;
	
		private Admin admin;

		public Dept() {
			super();
			// TODO Auto-generated constructor stub
		}

		public int getDid() {
			return did;
		}

		public void setDid(int did) {
			this.did = did;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Manager getManager() {
			return manager;
		}

		public void setManager(Manager manager) {
			this.manager = manager;
		}

		public List<Employee> getEmployees() {
			return employees;
		}

		public void setEmployees(List<Employee> employees) {
			this.employees = employees;
		}

		public Admin getAdmin() {
			return admin;
		}

		public void setAdmin(Admin admin) {
			this.admin = admin;
		}

		@Override
		public String toString() {
			return "Dept [did=" + did + ", name=" + name + ", manager=" + manager + ", employees=" + employees
					+ ", admin=" + admin + "]";
		}
	
		
}
