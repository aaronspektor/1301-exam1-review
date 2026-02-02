import java.util.Scanner;
import java.util.Arrays;

public class ArraysReviewMainOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i <arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        int min = arr[0];
        int sum = 0;
        for (int x : arr) { // This is a for-each loop, you can use normal for-loop as well
            if (x < min){
                min = x;
            }
            sum += x;
        }

        int min2 = arr[0];
        int sum2 = 0;
        // Normal for-loop
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min2){
                min2 = arr[i];
            }
            sum2 += arr[i];
        }

        // You can also do this separately in 2 loops too
        int min3 = arr[0];
        int sum3 = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min3){
                min3 = arr[i];
            }
        }

        for(int i = 0; i < arr.length; i++){
            sum3 += arr[i];
        }

        // Average is the sum divided by number of items, which is n
        // For reference, you can use either n or arr.length.
        // I would suggest using the length of the array because n will not always be defined
        double avg = (double) sum / n;

        // Now we just print everything out
        System.out.println("Min: " + min);
        System.out.println("Average: " + avg);


        // We take input for rows and cols
        System.out.print("Rows: ");
        int rows = sc.nextInt();
        System.out.print("Cols: ");
        int cols = sc.nextInt();


        // Make 2d array, similar to 1d but with two brackets
        int[][] matrix = new int[rows][cols];

        // We use a NESTED for loop here to fill the matrix
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrix[r][c] = r + c;
            }
        }

        // We use a NESTED for loop to print the matrix, too
        System.out.println("Matrix:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (c > 0) System.out.print(" ");
                System.out.print(matrix[r][c]);
            }
            System.out.println();
        }

        // Same thing here but you're adding to a sum variable and printing it
        int matrixSum = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrixSum += matrix[r][c];
            }
        }

        System.out.println("Matrix sum: " + matrixSum);

        sc.close();
    }
}
