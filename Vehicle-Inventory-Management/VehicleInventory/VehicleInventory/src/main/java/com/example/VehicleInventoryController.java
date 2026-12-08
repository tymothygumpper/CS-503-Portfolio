package com.example;

import java.util.NoSuchElementException;
public class VehicleInventoryController {
    private final VehicleInventoryView view;
    private final VehicleInventoryDao dao;
    private boolean running;
    public VehicleInventoryController(VehicleInventoryView view, VehicleInventoryDao dao) {
        this.view = view; this.dao = dao;
    }
    public void start() {
        running = true;
        while (running) {
            view.displayMainMenu();
            try {
                switch (view.enterMenuChoice("Enter a choice:")) {
                    case 1: listAllVehicles(); break;
                    case 2: createVehicle(); break;
                    case 3: findVehicle(); break;
                    case 4: deleteVehicle(); break;
                    case 5: shutDown("Good Bye!"); break;
                    // Out-of-range choices display an error and return to the menu.
                    default: view.displayMessage("Invalid choice!");
                }
            } catch (NoSuchElementException e) {
                // End of input cannot be recovered; terminate without a stack trace.
                shutDown("System shutting down!");
            }
        }
    }
    public void listAllVehicles() { view.displayAllVehicles(dao.getAllVehicles()); }
    public void createVehicle() {
        view.displayMessage("\nAdd Vehicle Menu:");
        try {
            view.enterVehicleType("Enter vehicle type (boat, car, or plane):");
            String type = view.getSelectedVehicleType();
            Vehicle vehicle = view.enterNewVehicleData(type);
            // Duplicate IDs are recoverable and must not modify the inventory.
            if (dao.getVehicle(vehicle.getId()) != null) {
                view.displayMessage("Vehicle ID already exists! Please try again!");
                return;
            }
            dao.addVehicle(vehicle);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            // Invalid numeric or Boolean creation input requires a clean shutdown.
            shutDown("Vehicle Creation failed!\nSystem shutting down!");
        }
    }
    public void findVehicle() {
        view.displayMessage("\nView Vehicle Menu:");
        try {
            Vehicle vehicle = dao.getVehicle(view.enterVehicleId("Enter Vehicle ID:"));
            // A missing ID is a normal search result, not an exception.
            if (vehicle == null) view.displayMessage("Vehicle not found!");
            else { view.displayMessage("Vehicle found!"); view.displayVehicleInfo(vehicle); }
        } catch (IllegalArgumentException | NoSuchElementException e) {
            // Invalid lookup IDs require shutdown rather than retrying.
            shutDown("Vehicle Search failed!\nSystem shutting down!");
        }
    }
    public void deleteVehicle() {
        view.displayMessage("\nRemove Vehicle Menu:");
        try {
            Vehicle vehicle = dao.getVehicle(view.enterVehicleId("Enter Vehicle ID:"));
            // Only report successful deletion when a matching vehicle was removed.
            if (vehicle != null && dao.removeVehicle(vehicle)) view.displayMessage("Vehicle removed!");
            else view.displayMessage("Vehicle not found!");
        } catch (IllegalArgumentException | NoSuchElementException e) {
            // Invalid deletion IDs require a clean shutdown.
            shutDown("Vehicle Deletion failed!\nSystem shutting down!");
        }
    }
    public void shutDown(String message) { view.displayMessage(message); running = false; }
}
