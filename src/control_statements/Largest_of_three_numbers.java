package control_statements;

public class Largest_of_three_numbers 
{

	public static void main(String[] args) 
	{
		int a=20,b=30,c=10;
		
		if(a>c && a>b)
			{
				System.out.println("largest value is: "+a);
			}
		else if(c>b && c>a)
			{
				System.out.println("largest value is: "+c);
			}
		else if(b>a && b>c)
			{
				System.out.println("largest value is: "+b);
			}
		

	}

}
