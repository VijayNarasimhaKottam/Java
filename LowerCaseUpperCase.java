package FlowControlStatements;

import java.util.Scanner;

public class LowerCaseUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a Alphabet: ");

		char c=s.next().charAt(0);
		
		if(c>='a' && c<='z'|| c>='A'&& c<='Z') {
			
			c=(char)(c-32);

			
			System.out.println(c);
			
		}
		

	}

}
