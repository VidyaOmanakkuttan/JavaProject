package javabasics;

public class Unary_operators 
{

	public static void main(String[] args) 
	{
		int v = 20;
		System.out.println(v);
		System.out.println(v++); // first assigns 20 to v then only increments. so v = 20 is printed
		System.out.println(v);  //incremented value 21 is printed
		System.out.println(++v);  //v is first incremented to value 22 and is printed
		System.out.println(v++);  // v = 22 is printed
		System.out.println(v);   // v = 23 
	}

}
