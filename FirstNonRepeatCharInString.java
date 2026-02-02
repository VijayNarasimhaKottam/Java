package Java;

import java.util.Scanner;

public class FirstNonRepeatCharInString {

    public static void main(String[] args) {
        
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Display a message asking user to enter a string
        System.out.print("Enter a string: ");
        
        // Read the entire line entered by the user and store it in 'input' variable
        String input = scanner.nextLine();
        
        // Loop through each character in the input string
        // Start from index 0 and continue until the end of the string
        for (int i = 0; i < input.length(); i++) {
            
            // Get the character at the current index and store it in variable 'c'
            char c = input.charAt(i);
            
            // Check if the character is non-repeating
            // indexOf(c) returns the first occurrence position of character c
            // lastIndexOf(c) returns the last occurrence position of character c
            // If both are equal, it means the character appears only once in the string
            if (input.indexOf(c) == input.lastIndexOf(c)) {
                
                // Print the first non-repeating character found
                System.out.println("First non-repeating character: " + c);
                
                // Close the Scanner resource to prevent memory leaks
                scanner.close();
                
                // Exit the program (return from main method)
                return;
            }
            // This else block will execute if the character is repeating
            else {
                System.out.println("All characters are repeating.");
                
                // Close the Scanner resource
                scanner.close();
                
                // Exit the program
                return;
            }
        }
    }

}
