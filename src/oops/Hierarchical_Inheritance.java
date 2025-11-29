package oops;

class phone
{
	public void callmethod()
	{
     System.out.println("call");
	}
}

class samsung extends phone           //first subclass of phone
{
	public void samsungmethod()
	{
		System.out.println("samsung properties");
	}
}

class iphone extends phone                  //second subclass inherited
{
	public void iphonemethod()
	{
	System.out.println("iphone properties");
	}
}



public class Hierarchical_Inheritance 
{

	public static void main(String[] args) 
	{
		//seperate object is created for each inherited class
		
		samsung ob1=new samsung();
		iphone ob2=new iphone();
		ob1.samsungmethod();
		ob1.callmethod();
		ob2.iphonemethod();
		ob2.callmethod();

	}

}
