package stringMethods;

public class String_functions
{

	public static void main(String[] args)
	{
		//TO FIND LENGTH OF STRING
		
		String a ="Welcome";
		System.out.println(a.length());
		 //or//
		int w= a.length();
		System.out.println("length:  "+w);
		
		
		
		//CONCATENATION OF TWO STRINGS
		
		String b="hello";
		String c=" world";
		System.out.println(b.concat(c));
		
		//OPERATORS USED WITH STRING
		
		System.out.println(b+c);
		System.out.println(b+c+1+2);
		System.out.println(1+2+b+c);
		
		//CASE CHANGING IN STRING
		
		String d="WElcome";
		System.out.println(d.toLowerCase());
		System.out.println(d.toUpperCase());
		
		//CONDITION CHECKING
		
		System.out.println(d.startsWith("W"));
		System.out.println(d.endsWith("d"));
		
		//TO COMPARE TWO STRINGS
		
		System.out.println();
		System.out.println();
		
		String e="abc";
		String f="Abc";
		System.out.println(e.equals(f));             //returns false
		System.out.println(e.equalsIgnoreCase(f));   //returns true

		//TO TRIM A STRING
		System.out.println();
		System.out.println();
		String g="  hello";
		System.out.println(g);
		System.out.println(g.trim());      //spaces Are removed
		
		//EXTRACTING SUBSTRING
		
		System.out.println();
		System.out.println();
		System.out.println(g.substring(2));
		System.out.println(g.substring(1, 4));       //will extract the characters from index 1 up to, but not including, index 4.
		
		//CONTAINS
		
		System.out.println();
		System.out.println();
		String h="Welcome to Luminar";
		System.out.println(h.contains("luminar"));  // case sensitive checking
		
		//REPLACE
		
		System.out.println();
		System.out.println();
		System.out.println(h.replace("Luminar", "Kochi"));
		
		//CHARAT
		
		System.out.println();
		System.out.println();
		System.out.println(h.charAt(8));   //spaces also taken as character
		
		//SPLIT :SPLITTING WORDS
		
		System.out.println();
		System.out.println();
		String words[]=h.split(" ");   //splited words are stored to array 'words'
		for(String k:words)
		{
			System.out.println(k);	  //array is printed using for each
		}
		
		//TO CHAR ARRAY: SPLITTING CHARACTERS
		
		System.out.println();
		System.out.println();
		String t="vidya";
		char s[]=t.toCharArray();
		for(char v:s)
		{
			System.out.println(v);
		}
		
		
		
		
		
	}

}
