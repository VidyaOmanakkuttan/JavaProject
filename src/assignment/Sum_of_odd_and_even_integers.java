package assignment;

import java.util.Scanner;

public class Sum_of_odd_and_even_integers {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int even=0,odd=0;
		int a[]=new int[10];
		System.out.println("enter 10 integers:");
		for(int i=0;i<10;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<10;i++)
		{
			if(a[i]%2==0)
			{
				even=even+a[i];
			}
			else if(a[i]%2!=0)
			{
				odd=odd+a[i];
			}
		}
		System.out.println("Sum of even integers: "+even);
		System.out.println("Sum of odd integers: "+odd);

	}

}
