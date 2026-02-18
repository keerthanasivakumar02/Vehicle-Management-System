import java.util.ArrayList;
import java.util.Scanner;

public class User {

    int userId;
    String name;

    static ArrayList<User> userList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Add User
    public static void addUser() {
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        userList.add(new User(id, name));
        System.out.println("User Added Successfully!");
    }

    // View Users
    public static void viewUsers() {
        if (userList.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        for (User u : userList) {
            System.out.println("ID: " + u.userId +
                    ", Name: " + u.name);
        }
    }
}
