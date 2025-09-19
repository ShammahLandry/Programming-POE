package com.mycompany.mavenproject1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();

        System.out.println("=== Welcome to the Login System ===\n");

        // --- Registration ---
        boolean registered = false;
        while (!registered) {
            System.out.println("=== User Registration ===");

            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            System.out.print("Enter cell number (+27XXXXXXXXX): ");
            String cell = scanner.nextLine();

            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();

            // Attempt registration
            String regMsg = login.registerUser(username, password, cell, firstName, lastName);
            System.out.println(regMsg); // Always show the result

            if (regMsg.equals("User registered successfully.")) {
                registered = true; // exit loop only if successful
            } else {
                System.out.println("Please fix the above errors and try again.\n");
            }
        }

        // --- Login ---
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("\n=== User Login ===");

            System.out.print("Enter username: ");
            String loginUsername = scanner.nextLine();

            System.out.print("Enter password: ");
            String loginPassword = scanner.nextLine();

            String loginMsg = login.returnLoginStatus(loginUsername, loginPassword);
            System.out.println(loginMsg);

            if (loginMsg.startsWith("Welcome")) {
                loggedIn = true; // exit loop only if login is successful
            } else {
                System.out.println("Please try again.\n");
            }
        }

        System.out.println("\nThank you for using the Login System!");
        scanner.close();
    }
}
