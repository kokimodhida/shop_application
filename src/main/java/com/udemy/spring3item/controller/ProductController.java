package com.udemy.spring3item.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.udemy.spring3item.Entity.Product;
import com.udemy.spring3item.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	private final ProductService productService;
	
	private ProductController(ProductService productService){
		this.productService = productService;
	}
	
	@GetMapping
	public List<Product> getAllProduct(){
		return productService.getAllProduct();
	}
}