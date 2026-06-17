package springdemo.demo.entity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Data {
	
	@Bean
	public Student abc()
	{
		return new Student();
	}
}
