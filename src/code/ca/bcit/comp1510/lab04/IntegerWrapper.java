package ca.bcit.comp1510.lab04;

import java.util.Scanner;

/**
 * IntegerWrapper class shows the use of the Integer wrapper class.
 * It shows binary, octal, and hexadecimal conversions, 
 * max/min constants, and string-to-int conversions.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class IntegerWrapper {
    /**
     * Drives the program.
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Read an integer and print binary, octal, and hex representations
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        System.out.println("Binary: " + Integer.toBinaryString(number));
        System.out.println("Octal: " + Integer.toOctalString(number));
        System.out.println("Hexadecimal: " + Integer.toHexString(number));

        // 2. Print max and min values for int
        System.out.println("Maximum Integer: " + Integer.MAX_VALUE);
        System.out.println("Minimum Integer: " + Integer.MIN_VALUE);

        // 3. Read two integers as Strings, convert, and add them
        System.out.print("Enter first integer: ");
        String str1 = scanner.next();
        System.out.print("Enter second integer: ");
        String str2 = scanner.next();
        
        // Wrapper class methods are used here
        int num1 = Integer.parseInt(str1);
        int num2 = Integer.parseInt(str2);
        int sum = num1 + num2;

        System.out.println("Sum: " + sum);

        scanner.close();
    }
}
