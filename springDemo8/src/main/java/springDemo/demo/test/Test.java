package springDemo.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import springDemo.demo.entity.Company;
import springDemo.demo.entity.User;

public class Test {
	public static void main(String[] args) {

		ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
		User u1 = (User) a.getBean("user1");
		System.out.println("User Details");
		System.out.println(u1.getId());
		System.out.println(u1.getName());
		System.out.println(u1.getAdhar());
		System.out.println(u1.getPanno());
		System.out.println(u1.getMailid());
		System.out.println(u1.getDob());
		System.out.println(u1.getMobileNo());
		System.out.println(u1.getAddress());
		System.out.println(u1.getRole());
		
		
	}
}
