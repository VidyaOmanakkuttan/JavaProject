package stringMethods;

public class String_reversal {

	public static void main(String[] args)
	{
		
		        String s= "vidya", temp="";
		        char a;
		     
		      
		      for (int i=0; i<s.length(); i++)
		      {
		        a= s.charAt(i); //get each character
		        temp= a+temp; //adds each character in front of the string
		      }
		      System.out.println("Reversed word is "+ temp);
		      
	}

}
