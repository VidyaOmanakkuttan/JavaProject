package control_statements;

public class Calculator_using_switch 
{

	public static void main(String[] args) 
	{
		int a,b,c,sum,diff,pdt,qot;
		a=3;
		b=2;
		c=3;
	
	switch(c)
	{
	case 1: sum=a+b;
	System.out.println("Sum = "+sum);
	break;
	case 2: diff=a-b;
	System.out.println("Difference = "+diff);
	break;
	case 3: pdt=a*b;
	System.out.println("Product = "+pdt);
	break;
	case 4: qot=a/b;
	System.out.println("Quotient = "+qot);
	default:
		System.out.println("Invalid operation");
	}

}}
