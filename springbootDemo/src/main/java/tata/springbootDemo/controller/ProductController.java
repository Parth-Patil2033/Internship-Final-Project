package tata.springbootDemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Product")
public class ProductController {
	//Whenever you deal with controller the method should be always public.
	@GetMapping
	public String getData()
	{
		return "Welcome to Product Controller";
	}
}
