package methodprograms;


////////////////area with return type and with parameter//////////////////////

public class Area_triangle 
{
public double area(int b,int h)
{
	double c=.5*b*h;
	return c;
}
	public static void main(String[] args)
	{
		Area_triangle ob=new Area_triangle();
		System.out.print("area of triangle: ");
		System.out.print(ob.area(12, 10));

	}

}
