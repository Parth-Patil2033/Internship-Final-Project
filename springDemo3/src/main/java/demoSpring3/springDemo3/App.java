package demoSpring3.springDemo3;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import springdemo.demo.entity.Dept;
import springdemo.demo.entity.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
       Dept d1 = (Dept) a.getBean("abc");
        System.out.println(d1.getId());
        System.out.println(d1.getName());
        System.out.println(d1.getEmployees());
    
    }
}

