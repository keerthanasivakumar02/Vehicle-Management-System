import java.util.ArrayList;
import java.util.Scanner;

public class Vehicle {

    int vehicleId;
    String brand;
    double pricePerDay;
    boolean isAvailable;

    static ArrayList<Vehicle> vehicleList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public Vehicle(int vehicleId, String brand, double pricePerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    // Add Vehicle
    public static void addVehicle() {
        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Price Per Day: ");
        double price = sc.nextDouble();

        vehicleList.add(new Vehicle(id, brand, price));
        System.out.println("Vehicle Added Successfully!");
    }

    // View Vehicles
    public static void viewVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("No vehicles available.");
            return;
        }

        for (Vehicle v : vehicleList) {
            System.out.println("ID: " + v.vehicleId +
                    ", Brand: " + v.brand +
                    ", Price/Day: " + v.pricePerDay +
                    ", Available: " + v.isAvailable);
        }
    }
}
