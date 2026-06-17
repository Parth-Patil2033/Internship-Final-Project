package springdemo.demo.demobean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import springdemo.demo.entity.Org;

@Configuration
@Import(Data.class)
public class Home {
	@Bean
	public Org org ()
	{
		return new Org();
	}
}
