package oops;

interface bike
{
	public void bikespeed();
	public void colour();
}


interface cars1 extends bike           //interface to interface inheritance---extends keyword is used
{
	public void carspeed();
	public void carcolour();
}


class swift implements cars1         //implements keyword used for interface-class inheritance
{

	@Override
	public void bikespeed() {
		System.out.println("bike speed");
		
	}

	@Override
	public void colour() {
		System.out.println("bike colour");
		
	}

	@Override
	public void carspeed() {
		System.out.println("wagonor speed");
		
	}

	@Override
	public void carcolour() {
		System.out.println("wagonor colour");
		
	}
	
}





public class InterfaceExample {

	public static void main(String[] args)
	{
		cars1 ob=new swift();
		ob.bikespeed();
		ob.colour();
		ob.carspeed();
		ob.carcolour();
		

	}

}
