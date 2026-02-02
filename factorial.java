package Java;
import java.util.Scanner;

public class factorial {

    public static void main(String[] args) {
        
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Display a message asking user to enter a number
        System.out.print("Enter a number to calculate its factorial: ");
        
        // Read the integer entered by the user and store it in 'number' variable
        int number = scanner.nextInt();
        
        // Initialize factorial variable to 1
        // This will store the result of factorial calculation
        int factorial = 1;
        
        // Loop from 1 to the entered number (inclusive)
        // Each iteration multiplies the current factorial value with the loop counter
        for (int i = 1; i <= number; i++) {
            
            // Multiply the current factorial value by i
            // factorial *= i is equivalent to: factorial = factorial * i
            // This progressively builds up the factorial value
            // Example: for number=5: 1*1=1, 1*2=2, 2*3=6, 6*4=24, 24*5=120
            factorial *= i;
        }
        
        // Print the final factorial result
        // Display the original number and its calculated factorial value
        System.out.println("The factorial of " + number + " is: " + factorial);
        
        // Close the Scanner resource to prevent memory leaks
        scanner.close();
    }
}
