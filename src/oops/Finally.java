package oops;

public class Finally {

	public static void main(String[] args)
	{
		System.out.println("started"); 
		try
		{
			int i=10;
			System.out.println(i/0); 
		}
		catch(ArithmeticException e)                //execution jumps to catch as try has an exception and displays reason for exception
		{
			System.out.println(e.getMessage()); 
		}
		finally
		{
			System.out.println("started finally"); 
		}
		System.out.println("end"); 
	}

}
