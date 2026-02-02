package basicPrograms;

import java.util.Scanner;

public class ReverseNum {
	public static void main(String [ ] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Number :");
		int n=s.nextInt();
		int revNum=0;
		while(n!=0)
		{
			revNum=(revNum*10)+n%10;
			n/=10;
		}
		System.out.println(revNum);
	}
}
