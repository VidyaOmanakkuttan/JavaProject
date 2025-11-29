package stringMethods;

public class String_methods {

	public static void main(String[] args)
	{
		String s="good";
		String s1="morning";
		String s2="MORNING";
		
		//equals function
		
		System.out.println(s.equals(s1));
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		
		//concatenation
		
		System.out.println(s.concat(s2));
		System.out.println(2+3+s+4+5);
		
		//starts with and ends with
		
		System.out.println(s.startsWith("morning"));
		
		//charAt
		
		System.out.println(s1.charAt(4));   //spaces also taken as character
		
		//uppercase and lowercase
		
		String d="WElcome";
		System.out.println(d.toLowerCase());
		System.out.println(d.toUpperCase());
		
		//trim
		
		String g="  hello";
		System.out.println(g);
		System.out.println(g.trim());      //spaces Are removed
		
		//length
		
		String a ="Welcome";
		System.out.println(a.length());
		 //or//
		int w= a.length();
		System.out.println("length:  "+w);
		
		//replace
		
		System.out.println(s.replace("good", "bad"));
		
		//tocharArray
		String t="vidya";
		char h[]=t.toCharArray();
		for(char v:h)
		{
			System.out.println(v);
		}
		
		
		
		//contains
		
		System.out.println(s.contains("oo"));
		
		//SPLIT :SPLITTING WORDS
		
		String str="good morning friends";
		
				String words[]=str.split(" ");   //splitting by space. splited words are stored to array 'words'
				for(String k:words)
				{
					System.out.println(k);	  //array is printed using for each
				}

	}

}
