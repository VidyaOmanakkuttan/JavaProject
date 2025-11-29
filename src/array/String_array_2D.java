package array;

import java.util.Scanner;

public class String_array_2D {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		String a[][]= new String[3][2];            //DECLARING ARRAY WITH ROW AND COLUMN SIZE
		System.out.println("ENTER THE NAMES AND PASSWORD :");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<2;j++)
			{
				a[i][j]= sc.next();
			}
		}
		
		System.out.println("THE DETAILS ARE:");
		//System.out.println("NAME   PASSWORD");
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
