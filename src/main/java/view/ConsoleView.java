package view;

import model.Vehicle;
import model.Car;
import model.Motorcycle;
import model.Truck;
import controller.VehicleController;
import exception.RepositoryException;

import java.util.Scanner;


public class ConsoleView {
    private static final double THRESHOLD = 1000.0;

    private final VehicleController controller;
    private final Scanner scanner =  new Scanner(System.in);

    public ConsoleView(VehicleController controller) {
        this.controller = controller;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            try {
                int option = readInt("Select an option: ");

                switch (option) {
                    case 1:
                        addVehicle();
                        break;
                    case 2:
                        removeVehicle();
                        break;
                    case 3:
                       printVehicles("All Vehicles", controller.getAllVehicles());
                        break;
                    case 4:
                        printVehicles("Vehicles with repair cost > " + THRESHOLD + " RON", controller.getVehiclesWithCostAbove(THRESHOLD));
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }catch(RepositoryException e){
                System.out.println("Error: " + e.getMessage());
            }catch(IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("Repair Shop Management System");
        System.out.println("1. Add Vehicle");
        System.out.println("2. Remove Vehicle");
        System.out.println("3. Show all Vehicles");
        System.out.println("4. Show vehicles with repair cost > " + THRESHOLD + " RON");
        System.out.println("0. Exit");
    }


    private void addVehicle() throws RepositoryException {
        System.out.println("Type: 1 = Car, 2 = Truck, 3 = Motorcycle");
        int type = readInt("Type: ");
        int id = readInt("Id: ");
        String brand = readLine("Brand: ");
        double cost = readDouble("Repair cost (RON): ");
        if (cost < 0) {
            throw new IllegalArgumentException("Repair cost cannot be negative.");
        }
        Vehicle vehicle;
        switch (type) {
            case 1:
                vehicle = new Car(id, brand, cost, readInt("Number of doors: "));
                break;
            case 2:
                vehicle = new Truck(id, brand, cost, readDouble("Load capacity (tons): "));
                break;
            case 3:
                vehicle = new Motorcycle(id, brand, cost, readInt("Engine (cc): "));
                break;
            default:
                throw new IllegalArgumentException("Unknown vehicle type.");
        }
        controller.addVehicle(vehicle);
        System.out.println("Vehicle added.");
    }

    private void removeVehicle() throws RepositoryException {
        controller.removeVehicle(readInt("Id of the vehicle to remove: "));
        System.out.println("Vehicle removed.");
    }

    public static void printVehicles(String title, Vehicle[] vehicles) {
        System.out.println(title);
        if (vehicles.length == 0) {
            System.out.println("  (none)");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println("  " + v);
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        try {
            return Integer.parseInt(readLine(prompt));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected an integer.");
        }
    }

    private double readDouble(String prompt) {
        try {
            return Double.parseDouble(readLine(prompt));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected a number.");
        }
    }

    public void loadSampleData() {
        try {
            controller.addVehicle(new Car(1, "Dacia Logan", 800, 4));
            controller.addVehicle(new Car(2, "BMW 320d", 2500, 4));
            controller.addVehicle(new Truck(3, "Volvo FH", 5400.50, 18));
            controller.addVehicle(new Truck(4, "MAN TGL", 1000, 7.5));
            controller.addVehicle(new Motorcycle(5, "Yamaha MT-07", 1200, 689));
            controller.addVehicle(new Motorcycle(6, "Honda CB125", 450, 125));
        } catch (RepositoryException e) {
            System.out.println("Error while loading test data: " + e.getMessage());
        }
    }


}
