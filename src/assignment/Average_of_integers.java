package assignment;

import java.util.Scanner;

public class Average_of_integers {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		double sum=0;
		double avg;
		int a[]=new int[10];
		System.out.println("enter 10 integers:");
		for(int i=0;i<10;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<10;i++)
		{
			sum=sum+a[i];
		}
		avg=sum/10;
		System.out.println("Average of numbers is: "+avg);

	}

}
