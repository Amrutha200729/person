import java.util.Scanner;

public class Java2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object to read user input

        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt(); // Read the integer entered by the user

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1; // Use long to handle potentially large factorial values
            for (int i = 1; i <= number; i++) {
                factorial *= i; // Multiply factorial by each number from 1 to 'number'
            }
            System.out.println("The factorial of " + number + " is: " + factorial);
        }

        input.close(); // Close the scanner to release system resources
    }
}