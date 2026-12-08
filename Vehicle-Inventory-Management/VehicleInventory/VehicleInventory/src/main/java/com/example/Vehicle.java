package com.example;

public class Vehicle {
    private int id;
    private String name;
    private double price;
    private boolean inStock;
    public Vehicle(int id, String name, double price, boolean inStock) {
        this.id = id; this.name = name; this.price = price; this.inStock = inStock;
    }
    public void setId(int id) { this.id = id; }
    public int getId() { return id; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public void setPrice(double price) { this.price = price; }
    public double getPrice() { return price; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }
    public boolean isInStock() { return inStock; }
}
