package FlowControlStatements;

import java.util.Scanner;

public class CharacterVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		char m=s.next().charAt(0);
		if((m>='a'&&m<='z')||(m>='A'&&m<='Z')) {
			System.out.println("Alphabet");
		}
		else if(m>='0'&&m<='9') {
			System.out.println("Digit");
		}
			
		else {
			System.out.println("Special Symbol");
		}

	}

}
