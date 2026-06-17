package demoSpring4.springDemo4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import springdemo.demo.entity.Org;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext a = new ClassPathXmlApplicationContext("applicationContext.xml");
        Org o1 = (Org) a.getBean("org1");
        System.out.println(o1.getRegno());
        System.out.println(o1.getName());
        System.out.println(o1.getAddresses());
        System.out.println(o1.getDepts());
        System.out.println(o1.getCeo());
        
        Org o2 = (Org) a.getBean("org2");
        System.out.println(o2.getRegno());
        System.out.println(o2.getName());
        System.out.println(o2.getAddresses());
        System.out.println(o2.getDepts());
        System.out.println(o2.getCeo());
    }
}
