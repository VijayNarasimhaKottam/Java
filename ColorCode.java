package FlowControlStatements;

import java.util.Scanner;

public class ColorCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner a=new Scanner(System.in);
         System.out.println("Enter a colorcode: ");
         char ColorCode=a.next().charAt(0);
         switch(ColorCode) {
         case 'R':
        	   System.out.println("RED");
        	   break;
         case 'B':
        	   System.out.println("BLUE");
        	   break;
         case 'G':
        	   System.out.println("GREEN");
        	   break;
         case 'Y':
        	   System.out.println("YELLOW");
        	   break;
         case 'O':
        	   System.out.println("ORANGE");
        	   break;
         case 'W':
        	   System.out.println("WHITE");
        	   break;
        default :
              System.out.println("Invaild Code");
         }
	}

}
