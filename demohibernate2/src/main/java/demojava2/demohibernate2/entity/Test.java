package demojava2.demohibernate2.entity;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import net.bytebuddy.asm.Advice.Return;

public class Test {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
	
}
