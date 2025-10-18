package com.example.telusko;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.telusko.model.Product;

@Repository
public interface Productrepo extends JpaRepository<Product, Integer>{

}
