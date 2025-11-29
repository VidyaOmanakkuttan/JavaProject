package oops;


public class Methd_ovrloading1
{
	
	// same method name but different arguments

	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}

	public void add(double a,int b,int c)
	{
		double d=a+b+c;
		System.out.println(d);
	}
	public void add()
	{
		int a=10,b=20,c=30;
		int d=a+b+c;
		System.out.println(d);
	}
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}

	
	
	public static void main(String[] args)
	{
		Methd_ovrloading1 obj=new Methd_ovrloading1();               //object created for the class in which method is created
		obj.add(2, 3);
		obj.add(3.5, 4, 6);
		obj.add();
		obj.add(4, 7.5);

	}

}
