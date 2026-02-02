import java.util.Scanner;

public class TypesNamesIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter your age in years: ");
        int age = sc.nextInt();

        System.out.print("Enter your height in inches: ");
        double inches = sc.nextDouble();

        int nextAge = age + 1;
        double cm = inches * 2.54;

        System.out.println("Hello, " + firstName + "!");
        System.out.println("Next year you will be " + nextAge + ".");

        System.out.print("Your height in centimeters is ");
        System.out.printf("%.2f.%n", cm);

        sc.close();
    }
}
