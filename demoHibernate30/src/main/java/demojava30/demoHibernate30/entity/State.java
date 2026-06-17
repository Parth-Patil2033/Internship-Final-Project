package demojava30.demoHibernate30.entity;

import java.util.List;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class State {
		@Id
		private int id;
		private String name;
		@OneToMany
		private List<District> districts;

		public State() {
			super();
			// TODO Auto-generated constructor stub
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public List<District> getDistricts() {
			return districts;
		}
		public void setDistricts(List<District> districts) {
			this.districts = districts;
		}
		@Override
		public String toString() {
			return "State [name=" + name + ", districts=" + districts + "]";
		}

}
