package methodprograms;

public class Area_using_different_methods {

	public static void main(String[] args)
	{
		Area_using_different_methods ob=new Area_using_different_methods();
		ob.square();
		
		ob.triangle();
		
		ob.circle(2.5);
		
		ob.rectangle(5, 8);
		

	}
	
	
	public void square()
	{
		int side=4;
		int square_area=side*side;
		System.out.println("area of square: "+square_area);
	}
	
	
	public double triangle()
	{
		int base=10;
	    int alt=4;
	    double c=0.5*base*alt;
	    System.out.println("area of triangle: "+c);
	    return c;
	    
		
	}
	
	public double circle(double r)
	{
		double circarea=3.14*r*r;
		System.out.println("area of circle: "+circarea);
		return circarea;
	}
	
	public void rectangle(int l,int b)
	{
		int rectarea=l*b;
		System.out.println("area of rectangle: "+rectarea);
	}

}
