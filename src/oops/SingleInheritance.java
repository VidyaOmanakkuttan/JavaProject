package oops;



	class Parent1                  //new class parent
	{
	int a;
	
	public void ParentMethod()           //constructor
	{
	System.out.println("parent class");
	}}
	
	class Child1 extends Parent1            //parent class inherited to child class
	{
		int b;
	
	public void Childmethod()
	{
		System.out.println("child class");
	}}
	
	public class SingleInheritance
	{
	
	public static void main(String[] args)
	{
		Child1 ob=new Child1();
		ob.Childmethod();
		ob.ParentMethod();
		

	}

}
