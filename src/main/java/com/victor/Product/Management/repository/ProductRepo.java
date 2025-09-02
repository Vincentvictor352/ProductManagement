package com.victor.Product.Management.repository;

import com.victor.Product.Management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> {

}
