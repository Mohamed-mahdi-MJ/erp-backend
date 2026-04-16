package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private ProductService serve;
	
	@PostMapping
	public Product create(@RequestBody Product pro) {
		return serve.save(pro);
	}
	
	
	 @PutMapping("/{id}")
	    public Product update(@PathVariable Long id, @RequestBody Product product) {
	        return serve.update(id, product);
	    }

	    @DeleteMapping("/{id}")
	    public String delete(@PathVariable Long id) {
	    	serve.delete(id);
	        return "Deleted";
	    }

}
