package basicPrograms;

import java.util.Scanner;

public class FibSeries {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number : ");
		int n=s.nextInt();
		int a=0,b=1,c;
		for(int i=1;i<=n;i++)
		{
			System.out.print(a+" ");
			c=a+b;
			a=b;
			b=c;
		}
		System.out.println();
	}

}
