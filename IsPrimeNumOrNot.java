package Java;

import java.util.Scanner;

public class IsPrimeNumOrNot {

    

    public static void main(String[] args) {
        
        // Create a Scanner object to read input from user
        Scanner scanner = new Scanner(System.in);
        
        // Display a message asking user to enter a number
        System.out.println("Enter a number to check if it is prime or not:");
        
        // Read the integer value entered by the user and store it in variable 'num'
        int num = scanner.nextInt();
        
        // Check if the number is less than or equal to 1
        // Numbers <= 1 are not prime by definition
        if(num <= 1){
            System.out.println(num + " is not a prime number");
        } 
        
        // Loop from 2 to num/2 to check for divisors
        // We only need to check up to num/2 because a number cannot have a divisor greater than half of itself
        for(int i = 2; i <= num/2; i++){
            
            // Check if num is divisible by i (if remainder is 0)
            // If yes, then num is not a prime number
            if(num % i == 0){
                System.out.println(num + " is not a prime number");
                // Exit the method (program terminates after this)
                return;
            }
        }
        
        // If the loop completes without finding any divisor, then num is a prime number
        System.out.println(num + " is a prime number");
    }
    }
