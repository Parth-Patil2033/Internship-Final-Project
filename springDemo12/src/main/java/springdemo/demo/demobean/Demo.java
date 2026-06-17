package springdemo.demo.demobean;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import springdemo.demo.entity.Address;
import springdemo.demo.entity.Employee;

@Configuration
public class Demo {
	@Bean
	public Address address()
	{
		return new Address();
	}
	
	@Bean
	public Employee employee()
	{
		return new Employee();
	}
}
