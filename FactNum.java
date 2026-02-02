package basicPrograms;

import java.util.Scanner;

public class FactNum {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number : ");
		int n=s.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			fact*=i;
			System.out.println(fact);
		}

	}

}
