package oops;

public class Exception_unchecked {

	public static void main(String[] args) {
	/*	int a=10,b=0;
		int c=a/b;
		System.out.println(c);
		System.out.println("stopped");  */
		
		//Exception in thread "main" java.lang.ArithmeticException: / by zero at oops.Exception_unchecked.main(Exception_unchecked.java:7)
		
		
		
		
		String name =null;
		System.out.println(name.length());
		
		//Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "name" is null
		//at oops.Exception_unchecked.main(Exception_unchecked.java:17)

		
		
		
		int a[]=new int[4];
		System.out.println(a[5]);
		
		//Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "name" is null
	//	at oops.Exception_unchecked.main(Exception_unchecked.java:17)

	}

}
