package basicPrograms;

import java.util.Scanner;

public class PrimeOrNot {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number : ");
		int n =s.nextInt();
		if(n<=1)
		{
			System.out.println("Is Not PrimeNumber :"+n);
			return;
		}
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
				System.out.println("Is Not PrimeNumber :"+n);
			return;
		}
		System.out.println("Is PrimeNumber :"+n);

	}

}
