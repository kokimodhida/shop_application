package com.udemy.spring3item.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.udemy.spring3item.Entity.Product;
import com.udemy.spring3item.repository.ProductRepository;

@Service
public class ProductService {
	private final ProductRepository productRepository;
	
	private ProductService(ProductRepository productRepository){
		this.productRepository = productRepository;
	}
	
	public List<Product> getAllProduct(){
		return productRepository.findAll();
	}
}
