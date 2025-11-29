package oops;

public class Methd_ovrloading3
{

	//same name different order of datatypes
	
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}

	public void add(double a,int b)
	{
		double d=a+b;
		System.out.println(d);
	}


	public static void main(String[] args)
	{
		Methd_ovrloading3 obj=new Methd_ovrloading3();
		obj.add(2, 3.2);
		obj.add(2.6, 3);

	}
}
