package tata.springbootproject2.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tata.springbootproject2.entity.Product;
import tata.springbootproject2.repository.ProductRepository;
import tata.springbootproject2.service.ProductService;
@Service
public class ProductServiceImple implements ProductService{
	@Autowired
	private ProductRepository productRepository;

	public ProductServiceImple(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}

	public ProductServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Product> fetchData() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}

	@Override
	public Product fetchData(int id) {
		// TODO Auto-generated method stub
		Product product = productRepository.findById(id).get();
		return product;
	}

	@Override
	public Product updateData(Product product, int id) {
		
		Product p1 = productRepository.findById(id).get();
		p1.setName(product.getName());
		p1.setCategory(product.getCategory());
		p1.setPrice(product.getPrice());
		return productRepository.save(p1);
		
	}

	@Override
	public Product saveData(Product product) {
		// TODO Auto-generated method stub
		return productRepository.save(product);
	}

	@Override
	public void deleteData(int id) {
		// TODO Auto-generated method stub
		productRepository.deleteById(id);
	}

}
