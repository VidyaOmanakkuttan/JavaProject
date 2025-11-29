package control_statements;

public class NestedIfEligible 
{

	public static void main(String[] args)
	{
		int age=20,weight=50;
		if(age>=18)
		{
			if(weight>=50)
			{
				System.out.println("ELIGIBLE FOR DONATION");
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
