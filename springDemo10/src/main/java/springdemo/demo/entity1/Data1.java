package springdemo.demo.entity1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class Data1 {
	
	@Bean
	@Scope("singleton")
	public Employee abc()
	{
		return new Employee();
	}
	
	@Bean
	@Scope("prototype")
	public Employee pqr() {
		
		return new Employee();
	}
}
