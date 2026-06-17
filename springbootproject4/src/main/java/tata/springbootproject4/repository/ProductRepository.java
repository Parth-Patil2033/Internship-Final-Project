package tata.springbootproject4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tata.springbootproject4.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{
	
	Product findByName(String name);
}