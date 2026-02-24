package com.inventory.dao;

import java.util.List;
import com.inventory.model.Product;

public interface ProductDao {

    void addProduct(Product product);

    List<Product> getAllProducts();

    void updateProduct(Product product);

    void deleteProduct(int id);

    Product getProductById(int id);   // NEW METHOD
}