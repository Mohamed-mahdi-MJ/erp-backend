package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.repo.ProductRepository;

@Service
public class ProductService {
	
		@Autowired
		private ProductRepository repo;
		
		public Product save(Product p) {
			return repo.save(p);
		}
		
		public List<Product> getAll() {
	        return repo.findAll();
	    }

	   public Product update(Long id, Product product) {
		   Product existing = repo.findById(id)
				   .orElseThrow(() -> new RuntimeException("Product not found"));
		   
		   existing.setName(product.getName());
	       existing.setPrice(product.getPrice());
	       existing.setQuantity(product.getQuantity());
	       
		   return repo.save(existing);
	   }

	    public void delete(Long id) {
	        repo.deleteById(id);
	    }
}
