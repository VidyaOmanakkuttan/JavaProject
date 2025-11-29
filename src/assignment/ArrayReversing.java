package assignment;

public class ArrayReversing
{

	public static void main(String[] args)
	{
		 int a[] = new int [] {10, 20, 30, 40, 50};  
	        System.out.println("Original array is: ");  
	        for (int i = 0; i < a.length; i++)
	        {  
	            System.out.print(a[i] + " ");  
	        }  
	        System.out.println(); 
	        System.out.println("Array in reverse order: ");  
	         
	        for (int i = a.length-1; i >= 0; i--)
	        {  
	            System.out.print(a[i] + " ");  
	        }  

	}

}
