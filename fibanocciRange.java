package Java;
import java.util.Scanner;

public class fibanocciRange {

    public static void main(String[] args) {
        
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Display a message asking user to enter the range
        System.out.print("Enter the range: ");
        
        // Read the first integer as the starting range (k)
        int k = scanner.nextInt();
        
        // Read the second integer as the ending range (l)
        int l = scanner.nextInt();
        
        // Initialize 'a' to 0 - this is the first Fibonacci number
        int a = 0;
        
        // Initialize 'b' to 1 - this is the second Fibonacci number
        int b = 1;
        
        // Print a message showing the range
        System.out.println("Fibonacci numbers in the range " + k + " to " + l + " are:");
        
        // Continue the loop as long as 'a' is less than or equal to the upper range limit (l)
        while (a <= l) {
            
            // Check if the current Fibonacci number 'a' is within the range
            // If 'a' is greater than or equal to the lower limit (k), print it
            if (a >= k) {
                System.out.print(a + " ");
            }
            
            // Calculate the next Fibonacci number by adding the current two numbers
            // c = a + b (sum of last two Fibonacci numbers)
            int c = a + b;
            
            // Move to the next Fibonacci number by shifting:
            // Assign 'b' to 'a' (second number becomes first)
            a = b;
            
            // Assign the newly calculated sum 'c' to 'b' (sum becomes second)
            b = c;
            
            // The loop continues, generating the next Fibonacci number in each iteration
        }
    }

}
