package oops;

abstract class Google
{
abstract void message(); // abstract class- without body
public void search()
{
	System.out.println("search details");
}
}



class Searchall extends Google
{

	@Override
	void message()
	{
		System.out.println("search all results");
		
	}
	
}


class Searchimage extends Google
{

	@Override
	void message()
	{
		System.out.println("search all images");
		
	}
	
}

class Searchlink extends Google
{

	@Override
	void message()
	{
		System.out.println("search all links");
		
	}
	
}
public class Abstractclass 
{

	public static void main(String[] args) 
	{
	Searchall s=new Searchall();
	Searchimage i=new Searchimage();
	Searchlink l=new Searchlink();
s.message();
s.search();
i.message();
i.search();
l.message();
l.search();
	}

}
