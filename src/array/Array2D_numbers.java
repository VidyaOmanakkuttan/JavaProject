package array;

import java.util.Scanner;

public class Array2D_numbers
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int a[][]= new int[3][2];            //DECLARING ARRAY WITH ROW AND COLUMN SIZE
		System.out.println("ENTER THE NUMBERS:");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<2;j++)
			{
				a[i][j]= sc.nextInt();
			}
		}
		
		System.out.println("THE NUMBERS ARE:");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.print(a[i][j]+"  ");
			}
			System.out.println();
		}
	
		
		
		
		

	}

}
