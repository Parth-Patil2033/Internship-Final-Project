package com.exhibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.exhibernate.entity.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
    	EntityManager em = emf.createEntityManager();
    	em.getTransaction().begin();
    	Employee e1 = new Employee();
    	//e1.setId(101);
    	e1.setName("Joe");
    	e1.setCity("Pune");
    	e1.setSalary(25000);
    	em.persist(e1);
    	
    	em.getTransaction().commit();
    	System.out.println("Data Added Sucessfully");
    }
}
