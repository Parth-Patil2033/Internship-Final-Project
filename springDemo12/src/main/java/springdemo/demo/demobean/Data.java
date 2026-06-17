package springdemo.demo.demobean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import springdemo.demo.entity.CEO;
import springdemo.demo.entity.Dept;
import springdemo.demo.entity.Employee;
@Configuration
@Import(Demo.class)
public class Data {
	@Bean
	public CEO ceo()
	{
		return new CEO();
	}
	
	@Bean
	public Dept dept()
	{
		return new Dept();
	}
}
