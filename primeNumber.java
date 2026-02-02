package FlowControlStatements;

import java.util.Scanner;

public class primeNumber {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Please Enter a Integer  Number");
		int n =s.nextInt();
		boolean flag=true;
		if(n<=1)
		{
			System.out.println("Is Neither Prime or Composite ");
				flag=false;
		}else{
		for(int i=3;i<=n/2;i++)
		{
			if(n%i==0){
				System.out.println("Is Not PrimeNumber");
			flag=false;
			break;
		}
		}
		if(flag)System.out.println("Is Prime Number");
	}
	}

}
