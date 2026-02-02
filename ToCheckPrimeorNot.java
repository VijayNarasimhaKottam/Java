package FlowControlStatements;

import java.util.Scanner;

public class ToCheckPrimeorNot {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=s.nextInt();
		boolean flag=true;
		if(n<=1) {
			System.out.println("Is Not Primenumber");
			flag=false;
			}else 
			{
				for(int i=2;i<=n/2;i++) {
					if(n%i==0) {
						System.out.println("Is Not Primenumber");
						flag=false;
						break;
					}
				}
				if(flag)
					System.out.println("Is a Primenumber");
			}
	}

}
