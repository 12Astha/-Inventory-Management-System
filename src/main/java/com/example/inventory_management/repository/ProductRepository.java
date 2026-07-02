package com.example.inventory_management.repository;

import com.example.inventory_management.model.Product;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {
    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Product product) {

        String sql = "INSERT INTO product(name, quantity, price) VALUES(?,?,?)";

        return jdbcTemplate.update(sql,
                product.getName(),
                product.getQuantity(),
                product.getPrice());
    }

    public List<Product> findAll() {

        String sql = "SELECT * FROM product";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Product.class));
    }

    public int updateQuantity(int id, int quantity) {

        String sql = "UPDATE product SET quantity=? WHERE id=?";

        return jdbcTemplate.update(sql, quantity, id);
    }

    public int deleteById(int id) {

        String sql = "DELETE FROM product WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }
}

