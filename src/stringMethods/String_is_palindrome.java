package stringMethods;

import java.util.Scanner;

public class String_is_palindrome {

	public static void main(String[] args)
	{
		String s;
		String rev = "";
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter a word: ");
		s=sc.next();
		for (int i = s.length()-1; i >=0 ; i--) 
			rev=rev+s.charAt(i);
		if(s.equals(rev))
			System.out.println("String is palindrome");
		else 
			System.out.println("String is not palindrome");

	}

}
