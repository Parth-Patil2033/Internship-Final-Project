package springdemo.demo.entity1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext a = new AnnotationConfigApplicationContext(Data1.class);
		//for singleton
		Employee e1 = (Employee) a.getBean("abc");
		e1.setId(105);
		e1.setName("Max");
		e1.setCity("Pune");
		
		Employee e2 = (Employee) a.getBean("abc");
		e2.setCity("Mumbai");
		System.out.println(e2.getCity());
		
		Employee e3 = (Employee) a.getBean("abc");
		System.out.println(e3.getCity());
    	}
}
