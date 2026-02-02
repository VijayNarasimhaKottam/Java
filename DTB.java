package basicPrograms;

import java.util.Scanner;

public class DTB {
public static void main(String[ ] args)
{
	Scanner scr=new Scanner(System.in);
	System.out.println("Enter a number");
	int n=scr.nextInt();
	int bin=0;
	int i=1;
	while(n>0)
	{
		int b=n%2;
		bin=(b*i)+bin;
		n/=2;
		i*=10;
	}
	System.out.println(bin);
}
}
