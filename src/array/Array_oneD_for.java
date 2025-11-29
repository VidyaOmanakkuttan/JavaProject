package array;

import java.util.Scanner;

public class Array_oneD_for 
{

	public static void main(String[] args)
	{

int a[]= new int[6];       //DECLARING ARRAY AND SIZE
Scanner sc=new Scanner(System.in);
System.out.println("ENTER THE NUMBERS:");
for(int i=0;i<6;i++)
{
	a[i]= sc.nextInt();     //READING VALUES INTO ARRAY
}

System.out.println("CREATED ARRAY IS: ");	
for(int i=0;i<6;i++)
{
	System.out.print(a[i]+" ");       //PRINT ARRAY USING FOR LOOP
}
		
		
		
		
		
		
		

	}

}
