package com.example;

public class Car extends Vehicle {
    private boolean awd;
    public Car(int id, String name, double price, boolean inStock, boolean awd) {
        super(id, name, price, inStock);
        this.awd = awd;
    }
    public void setAwd(boolean awd) { this.awd = awd; }
    public boolean isAwd() { return awd; }
}
