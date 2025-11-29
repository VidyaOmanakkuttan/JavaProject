package assignment;

public class LetterCount {

	public static void main(String[] args)
	{
		String s = "vidya";
	      int count = 0;
	      System.out.println("Word to be counted: "+s);
	      for (int i = 0; i < s.length(); i++)
	      {
	         if (Character.isLetter(s.charAt(i)))
	         count++;
	      }
	      System.out.println("Number of letters are: "+count);

	}

}
