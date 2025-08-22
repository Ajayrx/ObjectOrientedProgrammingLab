// Aim of the Experiment: Program to find the reverse of the string

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Call the function to reverse the string
        String reversed = reverseString(input);

        // Output the reversed string
        System.out.println("Reversed string: " + reversed);
        scanner.close();
    }

    public static String reverseString(String str) {

        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString();

    }
}