import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Add User");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. View Vehicles");
            System.out.println("5. View Users");
            System.out.println("6. View Rentals");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Vehicle.addVehicle();
                    break;
                case 2:
                    User.addUser();
                    break;
                case 3:
                    Rental.rentVehicle();
                    break;
                case 4:
                    Vehicle.viewVehicles();
                    break;
                case 5:
                    User.viewUsers();
                    break;
                case 6:
                    Rental.viewRentals();
                    break;
                case 7:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);
    }
}
