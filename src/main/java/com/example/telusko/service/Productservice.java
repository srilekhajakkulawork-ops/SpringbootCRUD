package com.example.telusko.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.telusko.Productrepo;
import com.example.telusko.model.Product;

@Service
public class Productservice {
	@Autowired
	Productrepo repo;
	
//	List<Product> products = new ArrayList<>(Arrays.asList(
//			new Product(100,"Iphone",2000),
//			new Product(101, "Samsung", 1500),
//			new Product(102,"Vivo", 1000)));
	
	public List<Product> getProducts()
	{
		return repo.findAll();
	}
	public Product getProductbyId(int prodId)
	{
		return repo.findById(prodId).orElse(new Product());
	}
	public void addProduct(Product prod)
	{
		repo.save(prod);
		
	}
	public void updateProduct(Product prod) {
		repo.save(prod);
	}
	public void deleteProduct(int prodId) {
		repo.deleteById(prodId);
		
		
	}

}
