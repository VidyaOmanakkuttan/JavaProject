package assignment;

import java.util.Scanner;

public class Digit_reversing {

	public static void main(String[] args)
	{
		 int r,sum=0,temp;
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter the number: ");
		  int n=sc.nextInt();  
		  
		  temp=n;    
		  while(n>0)   
		  {    
		   r=n%10;  
		   sum=(sum*10)+r;   
		   n=n/10;    
		  }    
		     
		   System.out.println("Original number:  "+temp);    
		   System.out.println("Rversed number: "+sum);

	}

}
