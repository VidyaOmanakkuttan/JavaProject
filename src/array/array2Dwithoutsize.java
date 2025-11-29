package array;

import java.util.Scanner;

public class array2Dwithoutsize
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int a[][]= {{1,2},{3,4},{5,6}};            //DECLARING ARRAY WITHOUT SIZE
		
		
		System.out.println("THE NUMBERS ARE:");
		for(int b[]:a)                     //STORING VALUES OF a TO TEMP ARRAY b
		{
			for(int v:b)                   //STORING VALUES OF b TO TEMP VARIABLE V
			{
				System.out.print(v+"  ");  //PRINT V (ACTUALLY a[] )
			}
			System.out.println();
		}

	}

}
