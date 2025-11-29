package methodprograms;


////////////////area with return type and without parameter//////////////////////

public class Area_circle
{
public double area()
{
	float radius = 4.2f;
	double c=3.14*radius*radius;
	return c;
	
}
	public static void main(String[] args)
	{
		Area_circle ob=new Area_circle();
		System.out.print("area of circle: ");
		System.out.print(ob.area());

	}

}
