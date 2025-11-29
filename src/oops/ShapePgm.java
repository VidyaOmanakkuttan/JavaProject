package oops;

class shape
{
	public void area()
	{
		System.out.println("area of Shapes");
	}
}

class rectangle extends shape
{
	
	
	@Override
	public void area()
	{
		
		super.area();
		int length=3,breadth=5;
		int area=length*breadth;
		System.out.println("area of rectangle: "+area);

	}
}

class circle extends shape
{
	
	@Override
	public void area() 
	{
		super.area();
		double radius=2.5;
		double area=3.14*radius*radius;
		System.out.println("area of circle: "+area);
	}

}

public class ShapePgm 
{

	public static void main(String[] args)
	{
		rectangle ob1=new rectangle();
		circle ob2=new circle();
		ob1.area();
		ob2.area();
		

	}

}
