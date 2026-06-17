package tata.springbootproject4.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.springbootproject4.entity.Product;
import tata.springbootproject4.repository.ProductRepository;

@RestController
@RequestMapping("/Home")
public class ProductController {
	@Autowired
	private ProductRepository productRepository;

	@GetMapping("/product")
	public ResponseEntity<List<Product>> getDataEntity()
	{
		List<Product> l1 = productRepository.findAll();
		
		return new ResponseEntity<List<Product>>(l1,HttpStatus.OK);
	}
	
	@GetMapping("/product/{name}")
	public Product getDataname(@PathVariable String name)
	{
		Product p1=productRepository.findByName(name);
		return p1;
	}
	
	@PostMapping("/save")
	public Product addProduct(@RequestBody Product product) {
		return productRepository.save(product);
		
	}
}
