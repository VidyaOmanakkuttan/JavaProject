package methodprograms;

public class Methodpg {

	public static void main(String[] args)           //object creation and calling is done only in main method
	{
		Methodpg ob=new Methodpg();
		ob.add();   // when called, executes the code in method add
		
		int subans= ob.sub(20, 10) ;  //values of a and b are given here for method sub()
		
		System.out.println(subans);
		
		int multy=ob.mul(); // calling mul method
		System.out.println(multy);
		
		ob.div(20, 2);     // calling div method

	}
	
	// without return type and without arguments
	
	public void add()
	{
		int a=10,b=20,c;
		c=a+b;
		System.out.println(c);
	}

	
	//with return and with arguments
	
	public int sub(int a,int b)
	{
		int c=a-b;
		return c;
	}
	
	
	//with return type and without parameter
	
	public int mul()
	{
		int a=9,b=7,c;
		c=a*b;
		return c;
	}
	
	
	//without return type and with parameter
	
	public void div(int a,int b)
	{
		int c= a/b;
		System.out.println(c);
	}
}
