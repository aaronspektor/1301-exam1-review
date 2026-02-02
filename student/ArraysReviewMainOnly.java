import java.util.Scanner;
import java.util.Arrays;

/**
 * ARRAYS (1D + 2D) + ITERATION
 *
 * CODE READING:
 * Q1: What is printed?
 *     int[] a = {2, 4, 6};
 *     a[1] = a[1] + 3;
 *     System.out.println(Arrays.toString(a));
 *     NOTE: toString() just prints the array in a nice format like [2, 7, 6] 
 *
 * Q2: What is printed?
 *     int[][] grid = new int[2][3];
 *     grid[0][2] = 5;
 *     System.out.println(grid[1][2]);
 *
 * Q3: What is printed?
 *     int[] b = {1, 2, 3, 4};
 *     int count = 0;
 *     for(int i = 0; i < b.length; i++) {
 *        if (b[i] % 2 == 0){
 *           count++;   
 *        }
 *     }
 *     System.out.println(count);
 *     
 *
 * CODE WRITING:
 * Part A (1D):
 * - Take an integer input for variable n
 * - Create int[] length n
 * - Read n integers
 * - Print:
 *     1) the array using Arrays.toString
 *     2) min value
 *     3) average as a double
 *
 * Part B (2D):
 * - Take input for rows and cols
 * - Create int[][] matrix, this is a 2d array
 * - Iterate through every position in the matrix
 * - Fill it with values matrix[r][c] = r + c
 * - Print it as a grid
 * - Print the sum of all values
 */
public class ArraysReviewMainOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Part A (1D)
        System.out.print("Enter n: ");
        int n = 0; // TODO: read n

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");
        // TODO: save integers into each index of the array using a for-loop
        // HINT: Use a for loop and then inside of the for-loop, do similar to what we did for n

        // TODO: print every item of the array
        // HINT: Use a for-loop
        // TODO: compute min
        // TODO: compute average (double)
        // HINT: average = sum of the items / number of items (we know # of items is n or arr.length)


        // Print outputs exactly like:
        // Array: [...]
        // Min: X
        // Average: Y

        // Part B (2D)
        System.out.print("Rows: ");
        int rows = 0; // TODO
        System.out.print("Cols: ");
        int cols = 0; // TODO

        int[][] matrix = new int[rows][cols];

        // TODO: fill matrix so matrix[r][c] = r + c using nested loops

        System.out.println("Matrix:");
        // TODO: print matrix (each row on a line, values separated by spaces)

        // TODO: compute sum of all matrix entries and print:
        // Matrix sum: Z

        sc.close();
    }
}
