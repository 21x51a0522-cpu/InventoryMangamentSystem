package com.inventory.model;

public class Product {

    private int id;
    private String name;
    private String category;
    private double price;

    // Default Constructor
    public Product() {}

    // Parameterized Constructor
    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Getters
    public int getId() { 
        return id; 
    }

    public String getName() { 
        return name; 
    }

    public String getCategory() { 
        return category; 
    }

    public double getPrice() { 
        return price; 
    }

    // Setters
    public void setId(int id) { 
        this.id = id; 
    }

    public void setName(String name) { 
        this.name = name; 
    }

    public void setCategory(String category) { 
        this.category = category; 
    }

    public void setPrice(double price) { 
        this.price = price; 
    }

    // toString Method
    @Override
    public String toString() {
        return "Product [id=" + id 
                + ", name=" + name 
                + ", category=" + category 
                + ", price=" + price + "]";
    }
}