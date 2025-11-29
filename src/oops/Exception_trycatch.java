package oops;

public class Exception_trycatch {

	public static void main(String[] args)
	{
		int a=10,b=0;
		try
		{
			int c=a/b;
			System.out.println(c); 
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());   // getting the exception message
		}
		System.out.println("completed");
		
		
		
		try
		{
		String s=null;
		System.out.println(s.length());
		}
		catch(Exception exc)
		{
			System.out.println(exc.getMessage());
		}
		System.out.println("hello");
	}

}
