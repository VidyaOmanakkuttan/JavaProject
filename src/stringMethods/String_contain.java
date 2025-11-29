package stringMethods;

public class String_contain
{

	public static void main(String[] args) 
	{
		//QUES:  input "java language is platform independent", check the string "language" is present in the given string.if present,print pass otherwise fail
		
		String s="java language is platform independent";
		System.out.println(s.contains("language"));
	
		
			if(s.contains("language"))
			{
				System.out.println("pass");
			}
			else
			{
				System.out.println("fail");
			}
		

	}

}
