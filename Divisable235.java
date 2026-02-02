package FlowControlStatements;

import java.util.Scanner;

public class Divisable235 {

	public static void main(String[] args) {
			Scanner s=new Scanner(System.in);
			System.out.println("Enter a Number :");
			int num=s.nextInt();
			int count=0;
			while(num>0)
			{
				if (num % 2 == 0 | num % 3 == 0 | num % 5 == 0) {
	                count = count + 1; 
			}
				System.out.println(count);
	}
	}
}
