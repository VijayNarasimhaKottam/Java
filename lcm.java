package basicPrograms;

import java.util.Scanner;

public class lcm {
public static void main(String[ ] args)
{
	Scanner scr=new Scanner (System.in);
	System.out.println("Enter two number :");
	int a=scr.nextInt();
	int b=scr.nextInt();
	int num=a>b?a:b;
	while(true)
	{
		if(num%a==0&&num%b==0)
		{
			System.out.println(num);
			break;  
	}
	num++;
}
}
}
