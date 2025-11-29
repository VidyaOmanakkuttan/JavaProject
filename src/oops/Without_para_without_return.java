package oops;

public class Without_para_without_return 
{
	
public void sum()     //new method sum is created
{
int a=10,b=20;
int c=a+b;
System.out.println(c);
}
	

public static void main(String[] args)       //main method created
{
	Without_para_without_return object=new Without_para_without_return();        // new object created
	object.sum();                            //calling sum using object
}

}
