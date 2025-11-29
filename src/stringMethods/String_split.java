package stringMethods;

public class String_split
{

	public static void main(String[] args)
	{
		String s="selenium web driver is used for webapplication testing";
		String a[]= s.split(" ");
		for(String i:a)
		{
			System.out.println(i);
			if(i.contains("webapplication"))
			{
				break;
			}
		}

	}

}
