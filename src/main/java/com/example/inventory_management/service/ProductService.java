package com.example.inventory_management.service;

import com.example.inventory_management.model.Product;
import com.example.inventory_management.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public String addProduct(Product product) {

        repository.save(product);

        return "Product Added Successfully";
    }

    public List<Product> getAllProducts() {

        return repository.findAll();
    }

    public String updateProduct(int id, int quantity) {

        repository.updateQuantity(id, quantity);

        return "Product Updated Successfully";
    }

    public String deleteProduct(int id) {

        repository.deleteById(id);

        return "Product Deleted Successfully";
    }
}

