package Java;

import java.util.Scanner;

public class Palindrame {

    public static void main(String[] args) {
         
         // Create a Scanner object to read input from the user
         Scanner scanner = new Scanner(System.in);
         
         // Display a message asking user to enter a string
         System.out.print("Enter a string to check if it is palindrome: ");
         
         // Read the entire line entered by the user and store it in 'original' variable
         String original = scanner.nextLine();
         
         // Initialize an empty string variable to store the reversed version of the input
         String reversed = "";
         
         // Loop through the original string from the last character to the first character
         // Start from original.length() - 1 (last index) and decrement i until it becomes -1
         for (int i = original.length() - 1; i >= 0; i--) {
             // Get the character at index i and append it to the 'reversed' string
             // This builds the string in reverse order
             reversed += original.charAt(i);
         }   
         
         // Compare the original string with the reversed string
         // If both strings are equal, it means the string is a palindrome
         if (original.equals(reversed)) {
             System.out.println("The string is a palindrome.");
         } 
         // If the strings are not equal, the string is not a palindrome
         else {
             System.out.println("The string is not a palindrome.");
         }
         
         // Close the Scanner resource to prevent memory leaks
         scanner.close();
    
    }

}
