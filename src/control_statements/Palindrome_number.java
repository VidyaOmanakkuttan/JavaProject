package control_statements;

import java.util.Scanner;

public class Palindrome_number {

	public static void main(String[] args) 
	{
	
		
		int r=0;
		int count=0;
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter a number: ");
		int a=sc.nextInt();
		int temp=a;
		while(a!=0)
		{
			r=a%10;
			count=count*10 + r;
			a=a/10;
		}
			System.out.println("Reversed number is: "+count);
			if (temp==count)
			{
				System.out.println("Entered number is palindrome");
				
			}
			else
			{
				System.out.println("Entered number is not palindrome");
			}
	}

}
