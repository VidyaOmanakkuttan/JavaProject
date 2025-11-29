package oops;


class Animal
{
		public void Animalmethod()
		{
			System.out.println("animal properties");
		}
	}
class Lion extends Animal
{
	public void Lionmethods()
	{
		System.out.println("lion roars");
	}
}
class Cub extends Lion
{
	public void Cubmethod()
	{
		System.out.println("cub properties");
	}
}
public class Multilevel_inheritance
{

	public static void main(String[] args) 
	{
		Cub ob=new Cub();
		ob.Cubmethod();
		ob.Lionmethods();
		ob.Animalmethod();
		

	}

}
