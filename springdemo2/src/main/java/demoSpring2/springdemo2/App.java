package demoSpring2.springdemo2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import demoSpring2.springdemo2.demo.Product;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
       Product p1 =(Product) a.getBean("pqr");
       System.out.println(p1);
        
    }
}
