package demoSpring1.springDemo1;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
    	Employee e1 = (Employee) a.getBean("abc");
    	System.out.println(e1.getId());
    	System.out.println(e1.getName());
    	System.out.println(e1.getCity());
        System.out.println( "Hello World!" );
    }
}
