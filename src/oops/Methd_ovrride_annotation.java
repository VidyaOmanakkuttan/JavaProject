package oops;


class carnew
{
	public void speed()
	{
		System.out.println("car speed");
	}
	public void power()
	{
		System.out.println("car power");
	}
}


class Bmw extends carnew
{
// create class then right click- source-override

	@Override
	public void speed() 
	{
		System.out.println("BMW speed");
		super.speed();
	}

	@Override
	public void power()
	{
		System.out.println("BMW power");
		super.power();
	}
	
	
	
	
}

public class Methd_ovrride_annotation
{

	public static void main(String[] args)
	{
	Bmw obj=new Bmw();
	obj.speed();
	obj.power();

	}

}
