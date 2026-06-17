package demoSpring5.springDemo5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import springdemo.demo.entity.Principal;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
        Principal p1 = (Principal) a.getBean("Pr");
        System.out.println("Principal id: "+p1.getId());
        System.out.println("Principal Name: "+p1.getName());
        System.out.println("City: "+p1.getCity());
        System.out.println("Salary"+p1.getSalary());
        System.out.println(p1.getCollege());
     }
}
