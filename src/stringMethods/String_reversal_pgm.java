package stringMethods;

import java.util.Scanner;

public class String_reversal_pgm 
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String st=sc.nextLine(); 
		String temp=" ";
        char ch;
      
      System.out.println("Original word: "+st);
   
      
      for (int i=0; i<st.length(); i++)
      {
        ch= st.charAt(i); //extracts each character
        temp= ch+temp; //adds each character in front of the existing string
      }
   
      System.out.println("Reversed word: "+ temp);
   
     
	}

}
