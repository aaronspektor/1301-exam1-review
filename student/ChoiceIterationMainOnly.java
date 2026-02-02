import java.util.Scanner;

/**
 * CHOICE + ITERATION (if-statements, for-loops, while-loops)
 *
 * CODE READING:
 * Q1: What is printed?
 *     int x = 3;
 *     if (x > 3) System.out.print("A");
 *     else if (x == 3) System.out.print("B");
 *     else System.out.print("C");
 *
 * Q2: What is printed?
 *     int sum = 0;
 *     for (int i = 1; i <= 4; i++) {
 *         sum += i;
 *     }
 *     System.out.println(sum);
 *
 * Q3: What is printed?
 *     int n = 10;
 *     while (n > 0) {
 *         n -= 4;
 *     }
 *     System.out.println(n);
 *
 * CODE WRITING:
 * Finish the menu program below.
 *
 * Menu:
 *   1) Even/Odd
 *   2) Sum 1..n
 *   3) Star Rectangle (rows x cols)
 *   0) Quit
 *
 * Requirements:
 * - Use a while loop to keep running until the user enters 0.
 * - Use if/else to handle the options.
 * - Use a for loop in option 2.
 * - Use nested loops in option 3.
 * 
 * - NOTE: THIS IS REALLY HARD, THIS MAY BE HARDER THAN ASSIGNMENT 2, TRY YOUR BEST!
 * - WE WILL GO OVER THE SOLUTION TOGETHER
 */
public class ChoiceIterationMainOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TODO: create an int variable called choice and initialize it
        // so the loop starts (example: -1)

        // TODO: write a while loop that runs until choice == 0
        // Inside the loop:
        // 1) print the menu
        // 2) read choice
        // 3) handle each option
        //
        // HINT: Handle each option with if/else if/else statements
        // (if choice == 1) { ... } else if (choice == 2) { ... } ...
        
        // Option 1) ask for an integer n and print "Even" or "Odd"
        // Take input for n and check if n % 2 == 0, then print either even or odd

        // Option 2) ask for n and compute sum = 1 + ... + n
        // Take input for n, use a for-loop to compute the sum from 1 to n, print sum

        // Option 3) ask for rows and cols and print a rectangle of '*'
        // Take input for rows and cols
        // Use nested for-loops to print the rectangle

        // Option 0) print "Goodbye!"
        // Exit the loop
    
        // Otherwise print "Invalid choice."

        sc.close();
    }
}
