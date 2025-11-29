package control_statements;

public class For_sumofnatural {

	public static void main(String[] args) 
	
	{
	
		
		//  SUM OF FIRST 100 NATURAL NUMBERS
		
        //method1


for(int i=0;i<=100;i++)
{
for(int j=1;j<=100;j++)
{
i=i+j;
}
System.out.println("Sum of first 100 natural numbers:"+i);
}



        //method 2


int sum=0;
for(int i=0;i<=100;i++)
{
sum=sum+i;
}
System.out.println("Sum of first 100 natural numbers:"+sum);






	}

}
