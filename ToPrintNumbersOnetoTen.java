package FlowControlStatements;

import java.util.Scanner;

public class ToPrintNumbersOnetoTen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the range of numbers: ");
		int n=s.nextInt();
		int m=s.nextInt();

		for(int i=n;i<=m;i++) 
		{
			System.out.print(i+"\t");
		}


	}

}
