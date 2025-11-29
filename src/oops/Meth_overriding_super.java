package oops;


//////////////////////////////////using super keyword////////////////////////

class Parent              //parent class
{
	public void phone()
	{
		
		System.out.println("NOKIA");
	}
}

class Child extends Parent           //child class with same method name but different implementation
{
	
	public void phone()
	{
	//System.out.println(super.name);
	super.phone();                  //access to parent class also
	System.out.println("iPHONE");
	}
}


public class Meth_overriding_super
{

		public static void main(String[] args)
		{
			Child obj=new Child();            //object created for child
			obj.phone();                 // calling method phone  using object

		}

}
