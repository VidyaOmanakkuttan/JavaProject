package control_statements;

public class Continue
{

	public static void main(String[] args) 
	{
		for(int i=1;i<=10;i++)
		{
			if(i==5)
			{
				continue;          //number 5 gets skipped
			}
			else
			{
				System.out.println(i);
			}
		}

	}

}
