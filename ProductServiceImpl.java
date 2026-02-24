package com.inventory.service;

import java.util.List;

import com.inventory.dao.ProductDao;
import com.inventory.dao.ProductDaoImpl;
import com.inventory.model.Product;

public class ProductServiceImpl implements ProductService {

    private ProductDao dao = new ProductDaoImpl();

    @Override
    public void addProduct(Product product) {
        dao.addProduct(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return dao.getAllProducts();
    }

    @Override
    public void updateProduct(Product product) {
        dao.updateProduct(product);
    }

    @Override
    public void deleteProduct(int id) {
        dao.deleteProduct(id);
    }

    @Override
    public Product getProductById(int id) {
        return dao.getProductById(id);
    }
}