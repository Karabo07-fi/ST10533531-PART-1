package com.mycompany.mavenproject5;

import java.util.Scanner;

public class Mavenproject5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("PLEASE REGISTER!");

        // USERNAME
        System.out.println("ENTER USERNAME");
        String username = input.nextLine();
        boolean validUsername = false;
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured.");
            validUsername = true;
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
        }

        // FIRST NAME
        System.out.println("ENTER FIRST NAME");
        String firstName = input.nextLine();
        System.out.println("First name captured: " + firstName);

        // LAST NAME
        System.out.println("ENTER LAST NAME");
        String lastName = input.nextLine();
        System.out.println("Last name captured: " + lastName);

        // PASSWORD
        System.out.println("CREATE PASSWORD");
        String password = input.nextLine();
        boolean validPassword = false;
        if (password.length() >= 8) {
            System.out.println("Password successfully captured.");
            validPassword = true;
        } else {
            System.out.println("Please ensure that the password contains at least eight characters, a capital letter, a number, and a special charecters.");
        }

        // CELLPHONE NUMBER
        System.out.println("ENTER YOUR CELLPHONE NUMBER (with international code):");
        String cellphoneNumber = input.nextLine();
        boolean validCellphone = false;
        if (cellphoneNumber.matches("\\+\\d{1,9}") && cellphoneNumber.length() <= 10) {
            System.out.println("Cell phone number successfully added.");
            validCellphone = true;
        } else {
            System.out.println("Cell phone number incorrectly formatted.");
        }

        // OUTCOME OF REGISTRATION
        if (validUsername && validPassword && validCellphone) {
            System.out.println("REGISTRATION SUCCESSFULL!");
        } else {
            System.out.println("REGISTRATION FAILED! Please try agin.");
        }

        // LOGIN SECTION
        System.out.println("--- LOGIN ---");
        System.out.println("ENTER YOUR USERNAME");
        String loginUsername = input.nextLine();

        System.out.println("ENTER YOUR PASSWORD");
        String loginPassword = input.nextLine();

        if (loginUsername.equals(username) && loginPassword.equals(password)) {
            System.out.println("Welcome " + firstName + " " + lastName + ", it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
    }
}