package Java;
import java.util.Scanner;

public class PrimeNumRange {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the starting number of the range: ");
        int start = scanner.nextInt();
        System.out.print("Enter the ending number of the range: ");
        int end = scanner.nextInt();
        System.out.println("Prime numbers between " + start + " and " + end + " are:");
        
        int count = 0; // Counter for prime numbers
        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++; // Increment the counter
            }
        }
        
        System.out.println("\nTotal prime numbers found: " + count); // Print the count
        scanner.close();
    }
    
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}