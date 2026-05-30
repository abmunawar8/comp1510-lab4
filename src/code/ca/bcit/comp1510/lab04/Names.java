package ca.bcit.comp1510.lab04;

import java.util.Scanner;

/**
 * Driver program for the Name class.
 * Reads a name from user input and prints it.
 * 
 * @author Abdullah Munawar
 * @version 2025
 */
public class Names {
    /**
     * Drives the program.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String first = scanner.nextLine();

        System.out.print("Enter middle name: ");
        String middle = scanner.nextLine();

        System.out.print("Enter last name: ");
        String last = scanner.nextLine();

        Name fullName = new Name(first, middle, last);

        System.out.println("Full name: " + fullName);

        scanner.close();
    }
}
