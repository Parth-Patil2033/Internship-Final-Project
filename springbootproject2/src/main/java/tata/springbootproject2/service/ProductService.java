package tata.springbootproject2.service;

import java.util.List;


import tata.springbootproject2.entity.Product;

public interface ProductService {
		List<Product> fetchData();
		Product fetchData(int id);
		Product updateData(Product product,int id);
		Product saveData(Product product);
		void deleteData(int id);
}
