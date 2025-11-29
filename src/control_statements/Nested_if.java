package control_statements;

public class Nested_if
{

	public static void main(String[] args)
	{
		int age=20,weight=45;
		if(age>18)
		{
			if(weight>50)
			{
				System.out.println("ELIGIBLE");
			}
			else
			{
				System.out.println("INELIGIBLE: UNDERWEIGHT");
			}
			
		}
		else
		{
			System.out.println("NOT ELIGIBLE");
		}

	}

}
