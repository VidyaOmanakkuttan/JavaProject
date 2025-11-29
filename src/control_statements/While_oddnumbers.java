package control_statements;

public class While_oddnumbers {

	public static void main(String[] args)
	{
		//PRINTING ODD NUMBERS BETWEEN 1 AND 10 ----------METHOD 1
		int j=1,i=0;
		System.out.println("odd numbers between 1 and 10:");		
				
		while(j<=10)
		{

			System.out.println(j);
			j=j+2;

		}
		
		
		//PRINTING ODD NUMBERS BETWEEN 1 AND 10 ----------METHOD 2
		
		System.out.println("odd numbers between 1 and 10:");
		
		while (i<=10)
		{
			if(i%2!=0)
			{
				System.out.print(i+",");
			}
			i++;
		}

	}

}
