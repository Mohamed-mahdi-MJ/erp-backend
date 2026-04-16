package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.repo.OrderRepository;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepository repo;
	
	 public Order createOrder(Order order) {
	        return repo.save(order);
	    }
	 
	 public List<Order> getAll() {
	        return repo.findAll();
	    }
}
