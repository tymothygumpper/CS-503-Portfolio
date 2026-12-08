package com.example;

import java.util.List;
public interface VehicleInventoryDao {
    List<Vehicle> getAllVehicles();
    void addVehicle(Vehicle vehicle);
    Vehicle getVehicle(int id);
    boolean removeVehicle(Vehicle vehicle);
}
