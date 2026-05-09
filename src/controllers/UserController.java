package controllers;

import models.User;
import services.UserService;

import java.util.List;
import java.util.Scanner;

public class UserController {
    private UserService userService;
    private Scanner scanner;

    public UserController(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public void handleRegister() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.println("Select Role:");
        System.out.println("1. Buyer");
        System.out.println("2. Seller");
        System.out.print("Choice: ");
        String roleChoice = scanner.nextLine();

        String role;
        if (roleChoice.equals("1")) {
            role = "Buyer";
        } else if (roleChoice.equals("2")) {
            role = "Seller";
        } else {
            System.out.println("Invalid choice. Registration failed.");
            return;
        }

        boolean success = userService.register(username, password, role);
        if (success) {
            System.out.println("User registered successfully. Let the bidding begin!");
        } else {
            System.out.println("Registration failed: Username already exists.");
        }
    }

    public void handleLogin() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean success = userService.login(username, password);
        if (success) {
            System.out.println("Welcome, " + username + "!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    public void handleLogout() {
        if (userService.getLoggedInUser() != null) {
            System.out.println("Goodbye, " + userService.getLoggedInUser().getUsername() + "!");
            userService.logout();
        } else {
            System.out.println("You are not logged in.");
        }
    }

    public void displayAllUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        System.out.println("\n--- All Users ---");
        for (User u : users) {
            System.out.printf("ID: %s | Username: %s | Role: %s\n", u.getId(), u.getUsername(), u.getRole());
        }
    }

    public void handleAdminRemoveUser() {
        displayAllUsers();
        System.out.print("\nEnter the Username of the user to remove (or type 'cancel'): ");
        String username = scanner.nextLine();

        if (username.equalsIgnoreCase("cancel"))
            return;

        if (username.equals(userService.getLoggedInUser().getUsername())) {
            System.out.println("You cannot remove yourself.");
            return;
        }

        boolean success = userService.removeUser(username);
        if (success) {
            System.out.println("User removed successfully.");
        } else {
            System.out.println("User not found.");
        }
    }
}
