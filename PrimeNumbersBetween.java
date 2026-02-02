package FlowControlStatements;

import java.util.Scanner;

public class PrimeNumbersBetween 
{
	public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the range of numbers: ");
	int n=s.nextInt();
	int m=s.nextInt();

	for(int i=n;i<=m;i++) 
	{
		
	
		
			if(i%2==0)
			{
			  System.out.println(i);
				
			}
		
		
	}

}
}
