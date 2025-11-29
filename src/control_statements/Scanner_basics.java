package control_statements;

import java.util.Scanner;

public class Scanner_basics {

	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter your name:");
		String name= sc.next();
		System.out.println("enter your age:");
		int age = sc.nextInt();
		System.out.println("enter a character");
		char s = sc.next().charAt(0);
		
		System.out.println("your name: "+name+"     "+"your age: "+age);
		

	}

}
