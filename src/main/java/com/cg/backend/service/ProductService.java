package com.cg.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.backend.entity.Product;
import com.cg.backend.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository repo;

	// add product
	public void addProduct(Product p) {
		repo.save(p);
	}

	// Get all products
	public List<Product> getAllProducts() {
		List<Product> products = repo.findAll();
		return products;
	}

	// Get Product by id
	public Product getProduct(int id) {
		Product product = repo.findById(id).get();
		return product;
	}

	// Delete Product
	public void deleteProduct(int id) {
		repo.deleteById(id);
	}

	// Update product
	public void updateProduct(Product p, int id) {
		Product product = repo.findById(id).get();
		product.setP_name(p.getP_name());
		product.setP_price(p.getP_price());
		product.setP_description(p.getP_description());

		repo.save(product);
	}
	
	//get product by pname
	public Product getProductbyname(String name) {
		Product product = repo.findbyproductname(name);
		if (product != null) {
			return product;
		}
		return null;
	}

}
