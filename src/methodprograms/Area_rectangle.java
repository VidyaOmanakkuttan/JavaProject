package methodprograms;

////////////////area without return type and with parameter//////////////////////

public class Area_rectangle 
{
public void area(int l,int b)
{
	int c= l*b;
	System.out.println("area of rectangle:  "+c);
}
	public static void main(String[] args) 
	{
		Area_rectangle ob=new Area_rectangle() ;
		ob.area(3, 5);

	}

}
