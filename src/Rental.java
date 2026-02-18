import java.util.ArrayList;
import java.util.Scanner;

public class Rental {

    int rentalId;
    int vehicleId;
    int userId;
    int days;
    double totalAmount;

    static ArrayList<Rental> rentalList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int rentalCounter = 1;

    public Rental(int rentalId, int vehicleId, int userId, int days, double totalAmount) {
        this.rentalId = rentalId;
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.days = days;
        this.totalAmount = totalAmount;
    }

    // Rent Vehicle
    public static void rentVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = sc.nextInt();

        Vehicle selectedVehicle = null;

        for (Vehicle v : Vehicle.vehicleList) {
            if (v.vehicleId == vehicleId && v.isAvailable) {
                selectedVehicle = v;
                break;
            }
        }

        if (selectedVehicle == null) {
            System.out.println("Vehicle not available!");
            return;
        }

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        boolean userExists = false;

        for (User u : User.userList) {
            if (u.userId == userId) {
                userExists = true;
                break;
            }
        }

        if (!userExists) {
            System.out.println("User not found!");
            return;
        }

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        double total = days * selectedVehicle.pricePerDay;

        selectedVehicle.isAvailable = false;

        rentalList.add(new Rental(rentalCounter++, vehicleId, userId, days, total));

        System.out.println("Vehicle Rented Successfully!");
        System.out.println("Total Amount: " + total);
    }

    // View Rentals
    public static void viewRentals() {

        if (rentalList.isEmpty()) {
            System.out.println("No rentals available.");
            return;
        }

        for (Rental r : rentalList) {
            System.out.println("Rental ID: " + r.rentalId +
                    ", Vehicle ID: " + r.vehicleId +
                    ", User ID: " + r.userId +
                    ", Days: " + r.days +
                    ", Total: " + r.totalAmount);
        }
    }
}
