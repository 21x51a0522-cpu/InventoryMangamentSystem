package com.inventory.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.inventory.factory.ConnectionFactory;
import com.inventory.model.Product;

public class ProductDaoImpl implements ProductDao {

    @Override
    public void addProduct(Product product) {

        try {
            Connection con = ConnectionFactory.getConnection();

            String query = "INSERT INTO product VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, product.getId());
            ps.setString(2, product.getName());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Product> getAllProducts() {

        List<Product> list = new ArrayList<>();

        try {
            Connection con = ConnectionFactory.getConnection();

            String query = "SELECT * FROM product";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateProduct(Product product) {

        try {
            Connection con = ConnectionFactory.getConnection();

            String query = "UPDATE product SET name=?, category=?, price=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, product.getName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteProduct(int id) {

        try {
            Connection con = ConnectionFactory.getConnection();

            String query = "DELETE FROM product WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Product getProductById(int id) {

        Product product = null;

        try {
            Connection con = ConnectionFactory.getConnection();

            String query = "SELECT * FROM product WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setCategory(rs.getString("category"));
                product.setPrice(rs.getDouble("price"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return product;
    }
}