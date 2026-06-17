package demojava5.demohibernateManytoMany.test;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.EntityManager;

import demojava5.demohibernateManytoMany.dbconnection.Dbconnection;
import demojava5.demohibernateManytoMany.entity.Subject;
import demojava5.demohibernateManytoMany.entity.Teacher;

public class Test {
	public static void main(String[] args) {
		EntityManager em = Dbconnection.Dbcon().createEntityManager();
		em.getTransaction().begin();
		
		Subject s1 = new Subject();
		s1.setId(101);
		s1.setName("Java");
		s1.setAuthor("ABC");
		
		
		Subject s2 = new Subject();
		s2.setId(102);
		s2.setName("Python");
		s2.setAuthor("EFG");
		
		Subject s3 = new Subject();
		s3.setId(103);
		s3.setName("C#");
		s3.setAuthor("PQR");
		
		Subject s4 = new Subject();
		s4.setId(104);
		s4.setName("C");
		s4.setAuthor("PKL");
		
		Subject s5 = new Subject();
		s5.setId(105);
		s5.setName("OS");
		s5.setAuthor("XYZ");
		
		Subject s6 = new Subject();
		s6.setId(106);
		s6.setName("BDA");
		s6.setAuthor("LMN");
		
		
		Subject s7 = new Subject();
		s7.setId(107);
		s7.setName("Blockchain");
		s7.setAuthor("ABS");
		
		Subject s8 = new Subject();
		s8.setId(108);
		s8.setName("ML");
		s8.setAuthor("JSW");
		
		Set<Subject> ssSet1 = new HashSet<Subject>();
		ssSet1.add(s1);
		ssSet1.add(s2);
		
		Set<Subject> ssSet2 = new HashSet<Subject>();
		ssSet2.add(s3);
		ssSet2.add(s4);
  		
		Set<Subject> ssSet3 = new HashSet<Subject>();
		ssSet3.add(s5);
		ssSet3.add(s6);
		
		Set<Subject> ssSet4 = new HashSet<Subject>();
		ssSet4.add(s7);
		ssSet4.add(s8);
		
		
		Teacher t1 = new Teacher();
		t1.setId(1);
		t1.setName("MAX");
		t1.setDept("ML");
		t1.setSalary(20000);
		t1.setSubjects(ssSet1);
		
		Teacher t2 = new Teacher();
		t2.setId(2);
		t2.setName("joe");
		t2.setDept("cse");
		t2.setSalary(25000);
		t2.setSubjects(ssSet2);
		
		Teacher t3 = new Teacher();
		t3.setId(3);
		t3.setName("Tim");
		t3.setDept("cse");
		t3.setSalary(30000);
		t3.setSubjects(ssSet3);
		
		
		Teacher t4 = new Teacher();
		t4.setId(4);
		t4.setName("David");
		t4.setDept("DS");
		t4.setSalary(40000);
		t4.setSubjects(ssSet4);
		
		Teacher t5 = new Teacher();
		t5.setId(5);
		t5.setName("Jay");
		t5.setDept("DL");
		t5.setSalary(45000);
		t5.setSubjects(ssSet1);
		
		em.persist(t1);
		em.persist(t2);
		em.persist(t3);
		em.persist(t4);
		em.persist(t5);
		
		Set<Teacher> sett1 = new HashSet<Teacher>();
		sett1.add(t1);
		sett1.add(t2);
		
		Set<Teacher> sett2 = new HashSet<Teacher>();
		sett2.add(t3);
		sett2.add(t4);
		
		Set<Teacher> sett3 = new HashSet<Teacher>();
		sett3.add(t5);
		
		s1.setTeachersSet(sett1);
		s1.setTeachersSet(sett2);
		s1.setTeachersSet(sett3);
		s1.setTeachersSet(sett1);
		s1.setTeachersSet(sett2);
		
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		em.persist(s4);
		em.persist(s5);
		em.persist(s6);
		em.persist(s7);
		em.persist(s8);
		
		em.getTransaction().commit();
	}
}
