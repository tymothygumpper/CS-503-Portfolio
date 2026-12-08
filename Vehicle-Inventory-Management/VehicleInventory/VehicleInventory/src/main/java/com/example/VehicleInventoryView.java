package com.example;

import java.util.List;
import java.util.Locale;
public class VehicleInventoryView {
    private final VehicleInventoryUI ui;
    private String selectedVehicleType;
    public VehicleInventoryView(VehicleInventoryUI ui) { this.ui = ui; }
    public void displayMainMenu() {
        ui.output("\nMain Menu\n1: Display All Vehicles.\n2: Add Vehicle.\n3: View Vehicle.\n4: Remove Vehicle.\n5: Exit.");
    }
    public void displayMessage(String message) { ui.output(message); }
    public void displayAllVehicles(List<Vehicle> vehicles) {
        ui.output("\nDisplay Vehicles Menu:");
        ui.output("ID |Name |Price |In Stock");
        for (Vehicle v : vehicles)
            ui.output(v.getId() + "  " + v.getName() + "  " + v.getPrice() + "  " + v.isInStock());
    }
    public void displayVehicleInfo(Vehicle v) {
        ui.output("ID: " + v.getId());
        ui.output("Name: " + v.getName());
        ui.output("Price: " + v.getPrice());
        ui.output("In Stock: " + v.isInStock());
        if (v instanceof Boat) ui.output("Hull Size: " + ((Boat)v).getHullSize());
        else if (v instanceof Car) ui.output("All Wheel Drive: " + ((Car)v).isAwd());
        else if (v instanceof Plane) ui.output("Twin Engine: " + ((Plane)v).isTwinEngine());
    }
    public int enterMenuChoice(String prompt) {
        // Invalid menu text is recoverable, unlike invalid vehicle data.
        try { return ui.inputInt(prompt); }
        catch (IllegalArgumentException | java.util.InputMismatchException e) { return -1; }
    }
    public void enterVehicleType(String prompt) {
        selectedVehicleType = readVehicleType(prompt);
    }
    public String getSelectedVehicleType() { return selectedVehicleType; }
    // Preserve the UML void signature while retaining the validated choice.
    private String readVehicleType(String prompt) {
        while (true) {
            String type = ui.inputString(prompt).trim().toLowerCase(Locale.ROOT);
            if (type.equals("boat") || type.equals("car") || type.equals("plane")) return type;
            // Unknown types are recoverable; repeat until a valid type is entered.
            ui.output("Invalid choice!");
        }
    }
    public int enterVehicleId(String prompt) { return ui.inputInt(prompt); }
    public Vehicle enterNewVehicleData(String vehicleType) {
        int id = enterVehicleId("Enter id:");
        String name = ui.inputString("Enter name:");
        double price = ui.inputDouble("Enter price:");
        boolean inStock = ui.inputBoolean("In stock? (Enter true or false):");
        switch (vehicleType) {
            case "boat": return new Boat(id, name, price, inStock, ui.inputDouble("Enter hull size:"));
            case "car": return new Car(id, name, price, inStock, ui.inputBoolean("All Wheel Drive? (Enter true or false):"));
            case "plane": return new Plane(id, name, price, inStock, ui.inputBoolean("Twin Engine? (Enter true or false):"));
            default: throw new IllegalArgumentException("Unknown vehicle type");
        }
    }
}
