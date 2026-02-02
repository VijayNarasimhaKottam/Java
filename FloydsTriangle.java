package FlowControlStatements;

import java.util.Scanner;

public class FloydsTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n;
		System.out.println("Enter a Number: ");
		Scanner s=new Scanner(System.in);
		 n=s.nextInt();
		 for(int i=0;i<=n;i++) {
			 for(int j=0;j<=i;j++) {

				 System.out.println("*");
				 
			 }
			 System.out.println();
		 }


	}

}
