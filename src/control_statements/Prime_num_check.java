package control_statements;

import java.util.Scanner;

public class Prime_num_check {

	public static void main(String[] args)
	{
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to be checked: ");
		num=sc.nextInt();
		if(num<=2)
		{
			System.out.println("Entered number is prime ");
		}
		for(int i=2;i<num;i++)
		{
			if(num%2==0)
			{
				System.out.println("Entered number is not prime ");
			}
			else
			System.out.println("Entered number is prime ");
			
		}
			
		

	}

}
