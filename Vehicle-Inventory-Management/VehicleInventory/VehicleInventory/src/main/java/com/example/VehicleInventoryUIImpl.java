package com.example;

import java.util.Scanner;
public class VehicleInventoryUIImpl implements VehicleInventoryUI {
    private final Scanner keyboard = new Scanner(System.in);
    public void output(String message) { System.out.println(message); }
    public String inputString(String prompt) {
        System.out.print(prompt + " ");
        return keyboard.nextLine().trim();
    }
    public int inputInt(String prompt) {
        // Parsing a complete line rejects non-integers and avoids leftover newline issues.
        return Integer.parseInt(inputString(prompt));
    }
    public double inputDouble(String prompt) {
        // Reject invalid numeric text and non-finite values such as NaN.
        double value = Double.parseDouble(inputString(prompt));
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid number");
        return value;
    }
    public boolean inputBoolean(String prompt) {
        // Boolean.parseBoolean alone would silently accept invalid text as false.
        String value = inputString(prompt);
        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false"))
            throw new IllegalArgumentException("Invalid boolean");
        return Boolean.parseBoolean(value);
    }
}
