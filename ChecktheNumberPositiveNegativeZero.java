package FlowControlStatements;

import java.util.Scanner;

public class ChecktheNumberPositiveNegativeZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner a=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number=a.nextInt();
		
		if(number>0) {
			System.out.println(number+" is a positive number");
		}
		else if(number<0)
		{
			System.out.println(number+" is a negative number");
		}
		else
		{
			System.out.println(number+" is a zero number ");
		}

	}

}
