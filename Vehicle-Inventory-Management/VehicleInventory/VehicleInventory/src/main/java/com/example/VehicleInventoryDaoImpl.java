package com.example;

import java.util.ArrayList;
import java.util.List;
public class VehicleInventoryDaoImpl implements VehicleInventoryDao {
    private final List<Vehicle> vehicles = new ArrayList<>();
    public List<Vehicle> getAllVehicles() { return new ArrayList<>(vehicles); }
    public void addVehicle(Vehicle vehicle) {
        // Reject null vehicles and duplicate IDs to protect the inventory.
        if (vehicle == null || getVehicle(vehicle.getId()) != null)
            throw new IllegalArgumentException("Vehicle ID already exists! Please try again!");
        vehicles.add(vehicle);
    }
    public Vehicle getVehicle(int id) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId() == id) return vehicle;
        }
        return null;
    }
    public boolean removeVehicle(Vehicle vehicle) { return vehicles.remove(vehicle); }
}
