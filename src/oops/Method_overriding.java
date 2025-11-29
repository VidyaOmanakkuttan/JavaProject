package oops;

class A              //parent class
{
	void m1()
	{
		int a=10;
		System.out.println(a);
	}
}

class B extends A            //child class with same method name but different implementation
{
	
	void m1()
	{
	int a=20;
	System.out.println(a);
	}
}

public class Method_overriding 
{

	public static void main(String[] args)
	{
		B obj=new B();            //object created for B
		obj.m1();                 // calling m1 using object

	}

}
