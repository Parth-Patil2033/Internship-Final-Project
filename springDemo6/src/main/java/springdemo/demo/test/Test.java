package springdemo.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import springdemo.demo.entity.Category;

public class Test {
	public static void main(String[] args) {
		ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
		Category c1 =(Category)a.getBean("cate1");
		System.out.println(c1.getCid());
		System.out.println(c1.getName());
		System.out.println(c1.getProducts());
	}
}
