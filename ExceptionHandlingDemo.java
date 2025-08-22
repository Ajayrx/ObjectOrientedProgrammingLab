//Aim of the Experiment:Program to demonstrate Exception Handling.

import java.util.Scanner;

public class ExceptionHandlingDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            // Code that may cause an exception
            System.out.print("Enter the first number: ");
            int numl = scanner.nextInt();

            System.out.print("Enter the second number: ");
            int num2 = scanner.nextInt();

            // Perform division
            int result = numl / num2;

            // Display the result
            System.out.println("Result of division: " + numl + "/" + num2 + "=" + result);

        } catch (ArithmeticException e) {
            // Catch division by zero exception
            System.out.println("Error: Division by zero is not allowed.");

        } catch (Exception e) {

            // Catch any other exceptions System.out.println("Error: " + e.getMessage());

        } finally {

            // Close the scanner
            scanner.close();
        }
    }
}
