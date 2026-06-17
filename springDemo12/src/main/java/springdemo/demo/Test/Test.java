package springdemo.demo.Test;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import springdemo.demo.demobean.Home;
import springdemo.demo.entity.Address;
import springdemo.demo.entity.CEO;
import springdemo.demo.entity.Dept;
import springdemo.demo.entity.Employee;
import springdemo.demo.entity.Org;

public class Test {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(Home.class);
		
		//Org Address
		Address a1 = (Address) ac.getBean("address");
		a1.setFlatno(11);
		a1.setArea("A");
		a1.setTown("Mumbai");
		a1.setCity("Mumbai");
		a1.setPincode("405123");
		
		List<Address> ll1 = new ArrayList<Address>();
		ll1.add(a1);
		
		
		//CEO Address
		Address a2 = (Address) ac.getBean("address");
		a2.setFlatno(101);
		a2.setArea("Sec B");
		a2.setTown("Mumbai");
		a2.setCity("Mumbai");
		a2.setPincode("413256");
		
		//Employee Address
		Address a3 = (Address) ac.getBean("address");
		a3.setFlatno(201);
		a3.setArea("sec c");
		a3.setTown("Pune");
		a3.setCity("Pune");
		a3.setPincode("456789");
		
		Address a4 = (Address) ac.getBean("address");
		a4.setFlatno(205);
		a4.setArea("sec g");
		a4.setTown("Karad");
		a4.setCity("karad");
		a4.setPincode("410256");
		
		Address a5 = (Address) ac.getBean("address");
		a5.setFlatno(205);
		a5.setArea("sec e");
		a5.setTown("Thane");
		a5.setCity("Thane");
		a5.setPincode("410746");
		
		Address a6 = (Address) ac.getBean("address");
		a6.setFlatno(205);
		a6.setArea("sec r");
		a6.setTown("Kolhapur");
		a6.setCity("Kolhapur");
		a6.setPincode("456256");
		
		
		//Employee Details
		
		Employee e1 = (Employee) ac.getBean("employee");
		e1.setId(1);
		e1.setName("Ram");
		e1.setSalary(25000);
		e1.setAddress(a3);
		
		Employee e2 = (Employee) ac.getBean("employee");
		e2.setId(2);
		e2.setName("Max");
		e2.setSalary(45000);
		e2.setAddress(a4);
		
		Employee e3 = (Employee) ac.getBean("employee");
		e3.setId(3);
		e3.setName("Jay");
		e3.setSalary(20000);
		e3.setAddress(a5);
		
		Employee e4 = (Employee) ac.getBean("employee");
		e4.setId(4);
		e4.setName("Sujal");
		e4.setSalary(55000);
		e4.setAddress(a6);
		
		List<Employee> l1 = new ArrayList<Employee>();
		l1.add(e1);
		l1.add(e2);
		
		List<Employee> l2 = new ArrayList<Employee>();
		l2.add(e3);
		l2.add(e4);
		
		//CEO Details
		
		CEO c1 = (CEO) ac.getBean("ceo");
		c1.setId(21);
		c1.setName("Joe");
		c1.setSalary(90000);
		c1.setAddress(a2);
		
		//Dept Details
		
		Dept d1 = (Dept) ac.getBean("dept");
		d1.setDid(50);
		d1.setName("ML");
		d1.setEmployees(l1);
		
		Dept d2 = (Dept) ac.getBean("dept");
		d1.setDid(51);
		d1.setName("Abhijit");
		d1.setEmployees(l2);
		
		List<Dept> l5 = new ArrayList<Dept>();
		l5.add(d1);
		l5.add(d2);
		
		//org Details
		
		Org o1 = (Org) ac.getBean("org");
		o1.setRegno(100);
		o1.setName("TCS");
		o1.setAddresses(ll1);
		o1.setDepts(l5);
		o1.setCeo(c1);
		
		System.out.println(o1);
		
	}
}
