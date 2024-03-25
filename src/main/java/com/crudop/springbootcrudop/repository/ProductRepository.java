package com.crudop.springbootcrudop.repository;

import com.crudop.springbootcrudop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    Product findByName(String name);
}

