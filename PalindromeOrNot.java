package basicPrograms;

import java.util.Scanner;

public class PalindromeOrNot {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n=s.nextInt();
		int revNum=0;
		while(n>0)
		{
			revNum=(revNum*10)+n%10;
			n/=10;
		}
		if(revNum==n)
		{
				System.out.println(revNum+" Is Palindrome");
		}
		else
			System.out.println(revNum+" Is Not Palindrome");
	}

}
