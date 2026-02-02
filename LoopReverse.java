package FlowControlStatements;

import java.util.Scanner;

public class LoopReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=0,revnum=0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number: ");
		n=s.nextInt();
		while(n!=0) {
			revnum=revnum*10;
			revnum=revnum+n%10;
			n=n/10;
			
		}
		System.out.println("Reverse specified number is:"+revnum);

	}

}
