import java.util.Scanner;

public class ChoiceIterationMainOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice = -1;

        while (choice != 0) {
            System.out.println();
            System.out.println("1) Even/Odd");
            System.out.println("2) Sum 1..n");
            System.out.println("3) Star Rectangle (rows x cols)");
            System.out.println("0) Quit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter an integer: ");
                int n = sc.nextInt();
                if (n % 2 == 0){
                    System.out.println("Even");
                } else {
                    System.out.println("Odd");
                }

            } else if (choice == 2) {
                System.out.print("Enter n (>= 1): ");
                int n = sc.nextInt();

                int sum = 0;
                for (int i = 1; i <= n; i++) {
                    sum += i;
                }
                System.out.println("Sum = " + sum);

            } else if (choice == 3) {
                System.out.print("Rows: ");
                int rows = sc.nextInt();
                System.out.print("Cols: ");
                int cols = sc.nextInt();

                for (int r = 0; r < rows; r++) {
                    for (int c = 0; c < cols; c++) {
                        System.out.print("*");
                    }
                    System.out.println();
                }

            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
