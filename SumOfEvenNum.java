package Java;
import java.util.Scanner;

public class SumOfEvenNum {
    
    public static void main(String[] args) {
        
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Display a message asking user to enter a positive integer
        System.out.print("Enter a positive integer: ");
        
        // Read the integer entered by the user and store it in 'number' variable
        int number = scanner.nextInt();
        
        // Initialize sum variable to 0
        // This will store the sum of all even numbers
        int sum = 0;
        
        // Loop from 1 to the entered number (inclusive)
        // This iterates through all numbers from 1 to number
        for (int i = 1; i <= number; i++) {
            
            // Check if the current number 'i' is even
            // i % 2 == 0 means the remainder when i is divided by 2 is 0 (even number)
            // If the condition is true, the number is even
            if (i % 2 == 0) {
                
                // Add the even number to the sum
                // sum += i is equivalent to: sum = sum + i
                // This accumulates the sum of all even numbers found
                sum += i;
            }
        }
        
        // Display the result showing the sum of all even numbers
        System.out.println("The sum of even numbers from 1 to " + number + " is: " + sum);
        
        // Close the Scanner resource to prevent memory leaks
        scanner.close();
    }
}
