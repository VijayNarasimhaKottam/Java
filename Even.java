package basicPrograms;

import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=s.nextInt();
		if(n%2==0)
		{
			System.out.println("Even Number : "+n);
		}else{
			System.out.println("Odd Number : "+ n);
		}

	}

}
