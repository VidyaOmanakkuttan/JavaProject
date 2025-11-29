package array;

import java.util.Scanner;

public class String_array {

	public static void main(String[] args)
	{
		String a[]= new String[3];       //DECLARING ARRAY AND SIZE
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE NAMES:");
		for(int i=0;i<3;i++)
		{
			a[i]= sc.next();     //READING VALUES INTO ARRAY
		}

		System.out.println("CREATED ARRAY IS: ");	
		for(int i=0;i<3;i++)
		{
			System.out.println(a[i]+" ");       //PRINT ARRAY USING FOR LOOP
		}
				
		System.out.println();
	}

}
