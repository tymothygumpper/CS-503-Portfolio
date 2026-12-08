package com.example;

public class App {
    public static void main(String[] args) {
        VehicleInventoryUI ui = new VehicleInventoryUIImpl();
        VehicleInventoryView view = new VehicleInventoryView(ui);
        VehicleInventoryDao dao = new VehicleInventoryDaoImpl();
        new VehicleInventoryController(view, dao).start();
    }
}
