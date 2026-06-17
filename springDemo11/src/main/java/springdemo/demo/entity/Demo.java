package springdemo.demo.entity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class Demo {
	@Bean
	@Scope("prototype")
	public Address pqr()
	{
		return new Address();
				
	}
}
