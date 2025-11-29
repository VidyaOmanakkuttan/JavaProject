package control_statements;

import java.util.Scanner;

public class Armstrong_number {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
        int r,sum=0;
        

		System.out.println("Enter a number: ");
		int a=sc.nextInt(); 
		int number=a;                        //1643 is the number entered....it is stored to another variable
		while(a!=0)
		{
			r=a%10;                     //3 taking the remainder(extracting digits)
			sum=sum+(r*r*r);                //27  performing cubing
			a=a/10;                     //164  removing last digits
			 
		}
		if (number==sum)     //checking sum with n because value of 'a' has been changed
		{
			System.out.println("Entered number is armstrong");
			
		}
		else
		{
			System.out.println("Entered number is not armstrong");
		}

	}

}
