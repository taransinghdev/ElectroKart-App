package com.example.electrokartapp;

import java.io.Serializable;

public class Product implements Serializable {

    private String name;
    private String price;
    private int image;
    private float rating;

    // ✅ Constructor
    public Product(String name, String price, int image, float rating) {
        this.name = name;
        this.price = price;
        this.image = image;
        this.rating = rating;
    }

    // ✅ Getters
    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public int getImage() {
        return image;
    }

    public float getRating() {
        return rating;
    }

    // ✅ (Optional) Setters – future use (edit/update product)
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }
}