package FlowControlStatements;

import java.util.Scanner;

public class ToCheckPrimeNumbers10to99 {
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=s.nextInt();
		int m=s.nextInt();
		boolean flag=true;
		for(int j=n;j<=m;j++)
		{
		if(j<=1) continue;
				flag=true;
				for(int i=3;i<=j/2;i++) 
				{
				if(j%i==0)
				{
					flag=false;
						break;
				}
				}
				if(flag)
				 System.out.print(j+" ");
		}
    }
}
