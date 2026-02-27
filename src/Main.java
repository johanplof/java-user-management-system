package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class User {
    private String name;
    private String email;
    private int id;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Email: " + email;
    }
}

class UserService {
    private List<User> users = new ArrayList<>();
    private int nextId = 1;

    public void addUser(String name, String email) {
        users.add(new User(nextId++, name, email));
    }

    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        users.forEach(System.out::println);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        int option;

        do {
            System.out.println("\n--- User Management System ---");
            System.out.println("1. Add User");
            System.out.println("2. List Users");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    userService.addUser(name, email);
                    break;
                case 2:
                    userService.listUsers();
                    break;
                case 0:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 0);

        scanner.close();
    }
}
