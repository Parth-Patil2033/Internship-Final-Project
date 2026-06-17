package demojava5.demohibernateManytoMany.dbconnection;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Dbconnection {

	public Dbconnection() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public static EntityManagerFactory Dbcon() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		return emf;
	}
}
