package array;

import java.util.Scanner;

public class Arraystring
{

	public static void main(String[] args)
	{

		String a[]= new String[6];
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE NAMES:");
		for(int i=0;i<6;i++)
		{
			a[i]= sc.next();
		}

		System.out.println("ENTERED NAMES ARE:");	
		for(int i=0;i<6;i++)
		{
			System.out.println(a[i]);
		}
		
		
		

	}

}
