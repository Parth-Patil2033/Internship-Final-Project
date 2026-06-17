package springdemo.demo.entity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext a1 = new AnnotationConfigApplicationContext(Home.class);
		
		Address a11 = (Address) a1.getBean("pqr");
		a11.setFlatno(12);
		a11.setArea("A");
		a11.setCity("Pune");
		
		Employee e1 = (Employee) a1.getBean("abc");
		e1.setId(101);
		e1.setName("Sujal");
		e1.setDept("CSE");
		e1.setAddress(a11);
		
		System.out.println(e1);
	}
}
