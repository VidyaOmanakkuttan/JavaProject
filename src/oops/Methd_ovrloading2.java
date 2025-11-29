package oops;

public class Methd_ovrloading2
{
	
	// same name different argument datatypes
	
	
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}

	public void add(int a,int b)
	{
		int d=a+b;
		System.out.println(d);
	}


	public static void main(String[] args)
	{
		Methd_ovrloading2 obj=new Methd_ovrloading2();
		obj.add(2, 3.2);
		obj.add(2, 3);

	}

}
