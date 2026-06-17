package demoSpring9.springDemo9;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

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
        //For Singleton
        Employee e1 = (Employee) a.getBean("abc");
        e1.setCity("Pune");
        System.out.println(e1.getCity());
       
        Employee e2 = (Employee) a.getBean("abc");
        System.out.println(e2.getCity());
        
        //For Prototype
        Employee e3 = (Employee) a.getBean("pqr");
        e3.setCity("Karad");
        System.out.println(e3.getCity());
        
        Employee e4 = (Employee) a.getBean("pqr");
        System.out.println(e4.getCity());
      
        
    }
}
