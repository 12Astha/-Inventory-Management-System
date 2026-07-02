package com.example.inventory_management.controller;

import com.example.inventory_management.model.Product;
import com.example.inventory_management.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public String addProduct(@RequestBody Product product) {
        System.out.println("Name = " + product.getName());
        System.out.println("Quantity = " + product.getQuantity());
        System.out.println("Price = " + product.getPrice());

        service.addProduct(product);

        return "Success";
    }


    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestParam int quantity) {
        return service.updateProduct(id, quantity);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }
}

