package basicPrograms;

import java.util.Scanner;

public class gcd {
public static void main(String[ ] args)
{
	Scanner scr=new Scanner(System.in);
	System.out.println("Enter two number:");
	int a=scr.nextInt();
	double b=scr.nextInt();
	for(int i=1;i<=a&&i<=b;i++)
		if(a%i==0&&b%i==0)
		{
			b=i;
		}
	System.out.println(b);
}
}
