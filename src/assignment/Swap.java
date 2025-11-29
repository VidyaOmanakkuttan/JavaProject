package assignment;

public class Swap {

	public static void main(String[] args)
	{
		int p =9,q=6;
		System.out.println("value of p before swap:"+p);
		System.out.println("value of q before swap:"+q);
		System.out.println("Number to be swapped is: "+p+""+q);
		p=p*q;
		q=p/q;
		p=p/q;
		System.out.println("value of p after swap:"+p);
		System.out.println("value of q after swap:"+q); 
		System.out.println("Number after swapping is: "+p+""+q);

	}

}
