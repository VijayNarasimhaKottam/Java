package Java;
import java.util.Scanner;

public class RemoveDuplicateCharsfromString {

    public static void main(String[] args) {
        // Create Scanner to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Ask user to enter a string
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        // Store the result of removing duplicates
        String result = "";
        
        // Loop through each character in the input string
        for (int i = 0; i < input.length(); i++) {
            // Get the current character
            char c = input.charAt(i);
            
            // Check if this character is already in the result string
            // If not found (indexOf returns -1), add it to result
            if (result.indexOf(c) == -1) {
                result += c;
            }
        }
        
        // Print the final result
        System.out.println("String after removing duplicate characters: " + result);
        
        // Close the scanner
        scanner.close();
    }
}
