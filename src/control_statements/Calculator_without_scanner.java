package control_statements;

public class Calculator_without_scanner 
{

	public static void main(String[] args)
	{
		int a=3,b=6,c=3,sum,diff,mul,div;
		System.out.println("NUMBERS ARE b = 6 & c = 3 ");
		switch(a)
		{
		
		case 1:
			sum = b+c;
			System.out.println("ADDITION OF NUMBERS:   "+sum);
			break;
		case 2:
			diff= b-c;
			System.out.println("DIFFERENCE OF NUMBERS:  "+diff);
			break;
		case 3:
			mul= b*c;
			System.out.println("PRODUCT OF NUMBERS:  "+mul);
			break;
		case 4:
			div= b/c;
			System.out.println("QUOTIENT OF NUMBERS:  "+div);
		    break;
			default:
				System.out.println("invalid operation");
		}

	}

}
