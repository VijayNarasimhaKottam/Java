package basicPrograms;

import java.util.Scanner;

public class multipicationTable {
public static void main (String [ ] args)
{
	Scanner scr =new Scanner (System.in);
	System.out.println("enter a number");
	int n=scr.nextInt();
	for(int i=0;i<=n;i++)
	System.out.print(n*i+" ");
}
}
