package array;

import java.util.Scanner;

public class Array_print_with_foreach_loop {

	public static void main(String[] args) 
	{
		int a[]=new int[4];
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the values");
		for(int i=0;i<4;i++)
		{
		a[i]=sc.nextInt();
		
		}
		System.out.println("array values are: "); 
		
		//for each loop used for printing
		for(int temp:a)
		{
			
			System.out.println(temp);
		}

	}

}
