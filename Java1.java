import java.util.Scanner; // Import the Scanner class to read user input

public class Java1 {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double num1 = input.nextDouble(); // Read the first number

        System.out.print("Enter the second number: ");
        double num2 = input.nextDouble(); // Read the second number

        // Calculate the sum
        double sum = num1 + num2;

        System.out.println("The sum is: " + sum); // Print the result

        input.close(); // Close the scanner to release resources
    }
}