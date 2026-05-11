package com.example.electrokartapp;

public class Order {

    private String name;
    private String price;
    private long timestamp;

    // 🔥 Empty constructor (IMPORTANT for Firebase)
    public Order() {
    }

    public Order(String name, String price, long timestamp) {
        this.name = name;
        this.price = price;
        this.timestamp = timestamp;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public long getTimestamp() {
        return timestamp;
    }
}