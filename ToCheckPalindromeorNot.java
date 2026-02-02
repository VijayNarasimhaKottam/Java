package FlowControlStatements;

import java.util.Scanner;

public class ToCheckPalindromeorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=s.nextInt();
		int sum=0,r;
		int temp=n;
		while(n>0) {
			r=n%10;
			sum=(sum*10)+r;
			n=n/10;
		}
		if(temp==sum)
			System.out.println(sum+ " is a Palindrome number");
		else
			System.out.println(sum+ " is Not a Palindrome number");

	}

}
