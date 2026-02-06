package com.cg.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.backend.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

	public Product findbyproductname(String p_name);

}
