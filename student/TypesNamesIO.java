import java.util.Scanner;

/**
 * TYPES + NAMES + SCANNER (Input/Output)
 *
 * CODE READING (answer on paper):
 * Q1: What is printed?
 *     int a = 7;
 *     double b = 2;
 *     System.out.println(a / b);
 *
 * Q2: What is printed?
 *     String s = "3";
 *     int n = Integer.parseInt(s);
 *     System.out.println(n + 4);
 *
 * Q3: What is printed?
 *     String name = "Ada";
 *     System.out.println("Hi " + name + 1);
 *
 * CODE WRITING:
 * Complete the TODOs so the program matches the example behavior.
 *
 * Example:
 *   Enter your first name: Ada
 *   Enter your age in years: 20
 *   Enter your height in inches: 65.5
 *   Hello, Ada!
 *   Next year you will be 21.
 *   Your height in centimeters is 166.37.
 *
 * Notes:
 * - 1 inch = 2.54 cm
 * - Print height in cm with exactly 2 digits after the decimal.
 */
public class TypesNamesIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TODO: read first name (String)
        System.out.print("Enter your first name: ");
        String firstName = ""; // TODO

        // TODO: read age (int)
        System.out.print("Enter your age in years: ");
        int age = 0; // TODO

        // TODO: read height in inches (double)
        System.out.print("Enter your height in inches: ");
        double inches = 0.0; // TODO

        // TODO: compute next year's age
        int nextAge = 0; // TODO

        // TODO: convert inches to centimeters
        double cm = 0.0; // TODO

        System.out.println("Hello, " + firstName + "!");
        System.out.println("Next year you will be " + nextAge + ".");

        System.out.print("Your height in centimeters is ");
        // TODO: print cm with exactly 2 decimals using printf
        // Example expected: 166.37
        // TODO

        sc.close();
    }
}
