package demojava5.demohibernateManytoMany.entity;
import java.util.Set;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Subject {
	@Id
	private int id;
	private String name;
	private String author;
	@ManyToMany(targetEntity = Teacher.class)
	private Set teachersSet;  //Here Set is used for avoiding Duplicates
	public Subject() {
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
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public Set getTeachersSet() {
		return teachersSet;
	}
	public void setTeachersSet(Set teachersSet) {
		this.teachersSet = teachersSet;
	}
	@Override
	public String toString() {
		return "Subject [id=" + id + ", name=" + name + ", author=" + author + ", teachersSet=" + teachersSet + "]";
	}
	
	
}
