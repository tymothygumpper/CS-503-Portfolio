
package com.example;

import java.util.List;
import java.util.Scanner;

public class DogController {

    Scanner keyboard = new Scanner(System.in);

    private final DogDao dao;

    public DogController(DogDao dao) {
        this.dao = dao;
    }

    public void start() {

        int choice = -1;

        while (choice != 0) {
            displayMenu();
            choice = enterChoice();

            switch (choice) {
                case 1:
                    listDogs();
                    break;
                case 2:
                    insertDog();
                    break;
                case 3:
                    findDog();
                    break;
                case 4:
                    editDog();
                    break;
                case 5:
                    removeDog();
                    break;
                case 0:
                    System.out.println("End!");
                    break;
                default:
                    System.out.println("Incorrect input!");
            }
        }

        System.exit(0);
    }

    public void displayMenu() {
        System.out.println();
        System.out.println("Malibu Kennels ");
        System.out.println("---------------- ");
    }

    public int enterChoice() {

        System.out.println("Enter a choice of 1(List), 2(Create), 3(Read), 4(Update), 5(Delete), or 0(Exit)!");
        System.out.print("Enter choice: ");
        int choice = keyboard.nextInt();
        return choice;
    }

    // Display all dogs in the list
    public void listDogs() {
        List<Dog> dogList = DogDaoImpl.dogs;

        for (Dog dog : dogList) {
            System.out.println("ID: " + dog.getId()
                    + ", Breed: " + dog.getBreed());
        }
    }

    // Add a new dog
    public void insertDog() {
        List<Dog> dogList = DogDaoImpl.dogs;

        System.out.print("Enter id: ");
        int id = keyboard.nextInt();
        keyboard.nextLine();

        System.out.print("Enter breed: ");
        String breed = keyboard.nextLine();

        Dog newDog = new Dog(id, breed);
        dogList.add(newDog);

        System.out.println("Dog added!");
    }

    // Find a dog by ID
    public void findDog() {
        List<Dog> dogList = DogDaoImpl.dogs;

        System.out.print("Enter id: ");
        int id = keyboard.nextInt();

        boolean found = false;
        Dog foundDog = null;

        for (Dog dog : dogList) {
            if (dog.getId() == id) {
                foundDog = dog;
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Dog found!");
            System.out.println("ID: " + foundDog.getId()
                    + ", Breed: " + foundDog.getBreed());
        } else {
            System.out.println("Dog not found!");
        }
    }

    // Update a dog's breed
    public void editDog() {
        List<Dog> dogList = DogDaoImpl.dogs;

        System.out.print("Enter id: ");
        int id = keyboard.nextInt();
        keyboard.nextLine();

        Dog foundDog = null;

        for (Dog dog : dogList) {
            if (dog.getId() == id) {
                foundDog = dog;
                break;
            }
        }

        if (foundDog != null) {
            System.out.print("Edit breed: ");
            String breed = keyboard.nextLine();

            foundDog.setBreed(breed);

            System.out.println("Dog updated!");
        } else {
            System.out.println("Dog not found!");
        }
    }

    // Remove a dog from the list
    public void removeDog() {
        List<Dog> dogList = DogDaoImpl.dogs;

        System.out.print("Enter id: ");
        int id = keyboard.nextInt();

        boolean found = false;
        Dog foundDog = null;

        for (Dog dog : dogList) {
            if (dog.getId() == id) {
                foundDog = dog;
                found = true;
                break;
            }
        }

        if (found) {
            dogList.remove(foundDog);
            System.out.println("Dog removed!");
        } else {
            System.out.println("Dog not found!");
        }
    }
}
