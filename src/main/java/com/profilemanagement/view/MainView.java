package com.profilemanagement.view;

import com.profilemanagement.controller.UserController;
import java.util.Scanner;

public class MainView {
    private UserController controller = new UserController();
    private Scanner scanner = new Scanner(System.in);

    public void startProgram() {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    viewAllUsers();
                    break;
                case 3:
                    viewUserById();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    public void showMenu() {
        System.out.println("\n=== Profile Management System ===");
        System.out.println("1. Add User Profile");
        System.out.println("2. View All Users");
        System.out.println("3. View My Profile (by ID)");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public void addUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (controller.addUser(name, email, password)) {
            System.out.println("✅ User added successfully!");
        } else {
            System.out.println("❌ Failed to add user.");
        }
    }

    public void viewAllUsers() {
        System.out.println("\n--- All Users ---");
        controller.showAllUsers();
    }

    public void viewUserById() {
        System.out.print("Enter User ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("\n--- User Profile ---");
        controller.showUserById(id);
    }
}