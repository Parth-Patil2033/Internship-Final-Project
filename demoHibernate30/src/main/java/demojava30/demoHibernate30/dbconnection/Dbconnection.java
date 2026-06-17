package demojava30.demoHibernate30.dbconnection;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Dbconnection {

	public Dbconnection() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public static EntityManagerFactory dbcon()
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		return emf;
	}
}
