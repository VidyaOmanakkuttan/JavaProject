package assignment;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
	       
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        int i=1,fact=1;
        if(num<0)
        {
        	System.out.println("Factorial not possible");
        }
        else if(num==0)
        {
        	System.out.println("Factorial = 1");
        }
        
        while(i<=num)
        {
            fact=fact*i;
            i++;
        }
        System.out.println("Factorial of the number: "+fact); 

	}

}
