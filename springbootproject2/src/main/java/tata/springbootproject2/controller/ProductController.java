package tata.springbootproject2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.springbootproject2.entity.Product;
import tata.springbootproject2.serviceimple.ProductServiceImple;

@RestController
@RequestMapping("/Product")
public class ProductController {
		@Autowired
		private ProductServiceImple productServiceImple;
			
		public ProductController() {
			super();
			// TODO Auto-generated constructor stub
		}

		public ProductController(ProductServiceImple productServiceImple) {
			super();
			this.productServiceImple = productServiceImple;
		}
	
		@GetMapping("/All")
		public ResponseEntity<List<Product>> allData()
		{	
			List<Product> l1 = productServiceImple.fetchData();
			return new ResponseEntity<List<Product>>(l1,HttpStatus.OK);
		}
		
		@GetMapping("/single/{id}")
		public ResponseEntity<Product> singleData(@PathVariable int id)
		{
			Product l1 = productServiceImple.fetchData(id);
			return new ResponseEntity<Product>(l1, HttpStatus.OK);
			
		}
		
		@PutMapping("/update/{id}")
		public ResponseEntity<Product> updateProduct(@RequestBody Product product,@PathVariable int id)
		{
			Product p1=productServiceImple.updateData(product, id);
			return new ResponseEntity<Product>(p1,HttpStatus.CREATED);
			
		}
		
		@PostMapping("/save")
		public ResponseEntity<Product> saveProduct(@RequestBody Product product)
		{
			Product p1=productServiceImple.saveData(product);
			return new ResponseEntity<Product>(p1,HttpStatus.CREATED);
			
		}
		
}
