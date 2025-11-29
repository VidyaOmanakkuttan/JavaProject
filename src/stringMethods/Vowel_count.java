package stringMethods;

import java.util.Scanner;

public class Vowel_count {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
	//	String s="Luminar Technolab";
		String st=sc.nextLine();     //string with space
		char h[]=st.toCharArray();
		int count=0;
		for(char v:h)
		{
			if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u')
			{
				count++;
			}
		}
		System.out.println("number of vowels in "+st+" is: "+count);

	}

}
