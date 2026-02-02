package basicPrograms;

import java.util.Scanner;

public class CountNum {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter A Number");
		int n=s.nextInt();
		int count=0;
		while(n>0)
		{
			n/=10;
			count++;
		}
			System.out.println("No Of Counts : "+ count);
	}

}
