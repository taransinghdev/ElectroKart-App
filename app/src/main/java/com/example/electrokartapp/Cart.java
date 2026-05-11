package com.example.electrokartapp;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private static Cart instance;
    private List<Product> cartProducts;

    // Private constructor
    private Cart() {
        cartProducts = new ArrayList<>();
    }

    // Singleton instance
    public static Cart getInstance() {
        if (instance == null) {
            instance = new Cart();
        }
        return instance;
    }

    // Add product
    public void addProduct(Product product) {
        cartProducts.add(product);
    }

    // Get products
    public List<Product> getProducts() {
        return cartProducts;
    }

    // Clear cart
    public void clearCart() {
        cartProducts.clear();
    }
}