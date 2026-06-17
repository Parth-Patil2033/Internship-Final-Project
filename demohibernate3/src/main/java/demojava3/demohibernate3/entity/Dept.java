package demojava3.demohibernate3.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Dept {
	@Id
	private int did;
	private String name;
	private String building;
	@OneToMany(targetEntity = Teacher.class)
	private List<Teacher> teachers;
	@OneToMany(targetEntity = Student.class)
	private List<Student> students;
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
	public String getBuilding() {
		return building;
	}
	public void setBuilding(String building) {
		this.building = building;
	}
	public List<Teacher> getTeachers() {
		return teachers;
	}
	public void setTeachers(List<Teacher> teachers) {
		this.teachers = teachers;
	}
	public List<Student> getStudents() {
		return students;
	}
	public void setStudents(List<Student> students) {
		this.students = students;
	}
	@Override
	public String toString() {
		return "Dept [did=" + did + ", name=" + name + ", building=" + building + ", teachers=" + teachers
				+ ", students=" + students + "]";
	}
	
	

}
