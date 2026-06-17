package demojava.demohibernate.dbconnection;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Dbconnection {

	private Dbconnection() {
		super();
		// TODO Auto-generated constructor stub
	}
		
	public static EntityManagerFactory dbCon()
	{
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("mysql");
		return emf;
		
	}
	
	
}
