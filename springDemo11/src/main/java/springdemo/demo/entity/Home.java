package springdemo.demo.entity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Scope;

@Configuration
@Import(Demo.class)
public class Home {
	@Bean
	@Scope("singleton")
	public Employee abc()
	{
		return new Employee();
	}

}
