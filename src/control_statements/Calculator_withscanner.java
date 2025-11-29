package control_statements;

import java.util.Scanner;

public class Calculator_withscanner
{

	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("ENTER FIRST NUMBER:");
		int b = sc.nextInt();
		System.out.println("ENTER SECOND NUMBER:");
		int c = sc.nextInt();
		System.out.println("ENTER VALUE OF a:");
		int a = sc.nextInt();
		int sum,diff,mul,div;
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
