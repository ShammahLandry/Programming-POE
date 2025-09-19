package com.mycompany.mavenproject1;

import java.util.regex.*;

public class Login {
    private String savedUsername;
    private String savedPassword;
    private String savedCell;
    private String firstName;
    private String lastName;

    // ✅ Username: must contain underscore + ≤ 5 characters
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // ✅ Password: must be >=8 chars, contain capital, number, and special char
    public boolean checkPasswordComplexity(String password) {
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
        return password.length() >= 8 && hasUpper && hasDigit && hasSpecial;
    }

    // ✅ Cell number: must start with +27 and contain 9 more digits
    // Referenced: OpenAI. (2025). ChatGPT [Large language model]. https://chat.openai.com/
    public boolean checkCellPhoneNumber(String cell) {
        return cell.matches("^\\+27\\d{9}$");
    }

    // ✅ Register a user with validation
    public String registerUser(String username, String password, String cell, String fName, String lName) {
        this.firstName = fName;
        this.lastName = lName;

        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cell)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        this.savedUsername = username;
        this.savedPassword = password;
        this.savedCell = cell;
        return "User registered successfully.";
    }

    // ✅ Verify login
    public boolean loginUser(String username, String password) {
        return username.equals(savedUsername) && password.equals(savedPassword);
    }

    // ✅ Return login status message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
