package oops;

abstract class Car
{
	abstract public void acceleration();
	abstract public void mileage();
}
 class Wagonor extends Car
{

	@Override
	public void acceleration() {
		System.out.println("wagonor speed");		
	}

	@Override
	public void mileage() {
		
		System.out.println("wagonor mileage");
	}
	
}
 
 
 
 
 class kia extends Car
 {

	@Override
	public void acceleration() {
		System.out.println("kia speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("kia mileage");
		
	}
	 
 }
 
 
 
public class Abstraction {

	public static void main(String[] args)
	{
		Car ob1=new Wagonor();         //object not created for abstract class...so created for Wagonor class
		ob1.acceleration();
		ob1.mileage();
		
		Car ob2=new kia();
		ob2.acceleration();
		ob2.mileage();

	}

}

