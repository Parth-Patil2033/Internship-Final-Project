package springdemo.demo.entity2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(AppConfig.class);
		Student s1 = (Student) ac.getBean("student");
		System.out.println(s1);
		
	}
}
