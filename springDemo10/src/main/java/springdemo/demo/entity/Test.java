package springdemo.demo.entity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Test {
	public static void main(String[] args) {
		ApplicationContext a = new AnnotationConfigApplicationContext(Data.class);
		Student s1 =(Student) a.getBean("abc");
		
		s1.setId(101);
		s1.setName("John");
		s1.setCity("satara");
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getCity());
	}
}
