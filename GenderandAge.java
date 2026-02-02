package FlowControlStatements;

import java.util.Scanner;

public class GenderandAge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter gender and age: ");
        String gender=s.next();
   
        int age=s.nextInt();
        if(gender.equalsIgnoreCase("Female")) 
        
        {
        	if(age>=1&&age<=58)
        		System.out.println("Interst=8.2%");
           else
        	   if(age>58&&age<=100)
        	   System.out.println("Interst=9.2%");
               else
        	   System.out.println("No Result");
        }
        else 
        {
        	if(age>=1&&age<=58)
        		System.out.println("Interst=8.4%");
        	else
        		if(age>58&age<=100)
        			System.out.println("Interst=10.5%");
        	else
        		System.out.println("No Result");
        }
        
	}

}
