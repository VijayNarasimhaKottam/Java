package basicPrograms;

import java.util.Scanner;

public class BTD {
public static void main(String[ ] args)
{
	Scanner scr=new Scanner(System.in);
	System.out.println("Enter a number:");
	int n=scr.nextInt();
	int dec=0;
	int i=1;
	while(n>0)
	{
		dec+=(n%10)+i;
		i*=2;
		n/=10;
	}
	System.out.println(dec);
}
}
