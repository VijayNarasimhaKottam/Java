package Java;
import java.util.Scanner;

public class EvenOrOdd {

    public static void main(String[] args) {
        
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Display a message asking user to enter an integer
        System.out.print("Enter an integer: ");
        
        // Read the integer entered by the user and store it in 'number' variable
        int number = scanner.nextInt();

        // Check if the number is even
        // number % 2 == 0 means the remainder when number is divided by 2 is 0
        // If the remainder is 0, the number is even
        if (number % 2 == 0) {
            
            // If condition is true, print that the number is even
            System.out.println(number + " is an even number.");
        } 
        // If the number is not even, it must be odd
        else {
            
            // Print that the number is odd
            System.out.println(number + " is an odd number.");
        }
        
        // Close the Scanner resource to prevent memory leaks
        scanner.close();
    }

}
