package demojava4.demohibernate4.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
@Entity
public class State {
	@Id
	private int id;
	private String name;
	@OneToMany(targetEntity = Districts.class)
	private List<Districts> districts;
	public State() {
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
	public List<Districts> getDistricts() {
		return districts;
	}
	public void setDistricts(List<Districts> districts) {
		this.districts = districts;
	}
	@Override
	public String toString() {
		return "State [id=" + id + ", name=" + name + ", districts=" + districts + "]";
	}
	
}
