package basicPrograms;

import java.util.Scanner;

public class ArmStrongNum {

	public static void main(String[] args) {
		Scanner  s=new Scanner (System.in);
		System.out.println("Enter A Number :");
		int num=s.nextInt();
		int count=0;
		while(num>0)
		{
			num/=10;
			count++;
		}
			System.out.println("No Of Count : "+count);
			int sum=0;
			while(num>0)
			{
				int rem=num%10;
				int p=1;
				for(int i=0;i<=count;i++)
				{
					p*=rem;
				}
				sum+=p;
				num/=10;
			}
			
			System.out.println(sum);
			if(sum==num)
				System.out.println("Is ArmStrong Number : ");
			else
			System.out.println("Is Not ArmStrong Number : ");
	}

}
