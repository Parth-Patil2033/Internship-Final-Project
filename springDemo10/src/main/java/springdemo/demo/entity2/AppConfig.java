package springdemo.demo.entity2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean
	public Address address()
	{
		Address a1 = new Address();
		a1.setFlatno(10);
		a1.setArea("A");
		a1.setCity("Satara");
		return a1;	
	}
	
	@Bean
	public Student student()
	{
		Student s1 = new Student(111,"Max","CSE",address());
		return s1;
		
	}
}
