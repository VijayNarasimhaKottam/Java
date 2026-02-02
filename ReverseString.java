package Java;

import java.util.Scanner;

public class ReverseString {
    
    public static void main(String[] args) {
    // Create a Scanner object to read user input from console
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter a string to reverse: ");
    // Read the entire line of input from user
    String original = scanner.nextLine();
    // Initialize an empty string to store the reversed result
    String reversed = "";

    // Loop through the string from the last character to the first character
    // i starts at the last index (length - 1) and decrements until it reaches 0
    for (int i = original.length() - 1; i >= 0; i--) {
    // Get the character at position i and append it to the reversed string
    reversed += original.charAt(i);
    }

    // Display the original string entered by the user
    System.out.println("Original String: " + original);
    // Display the reversed string
    System.out.println("Reversed String: " + reversed);
// Close the Scanner to prevent resource leak
scanner.close();
}
}

