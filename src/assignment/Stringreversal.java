package assignment;

public class Stringreversal {

	public static void main(String[] args)
	{
		String s= "Luminar", temp="";
        char ch;
      
      System.out.println("Original word: "+s);
   
      
      for (int i=0; i<s.length(); i++)
      {
        ch= s.charAt(i); //extracts each character
        temp= ch+temp; //adds each character in front of the existing string
      }
      System.out.println("Reversed word: "+ temp);

	}

}
