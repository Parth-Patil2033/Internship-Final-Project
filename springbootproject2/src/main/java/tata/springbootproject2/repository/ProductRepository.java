package tata.springbootproject2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tata.springbootproject2.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}
