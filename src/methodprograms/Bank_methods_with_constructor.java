package methodprograms;

public class Bank_methods_with_constructor
{
int accnum;
String name;
double balance;


//creating parameterised constructor for bank details

public Bank_methods_with_constructor(int accnum,String name,double balance)
{
	this.accnum=accnum;
	this.balance=balance;
	this.name=name;
}

public void display()
{
	System.out.println("Account Number: "+accnum);
	System.out.println("Account holder: "+name);
	System.out.println("Account balance: "+balance);
	System.out.println();
	System.out.println("************************************");
	System.out.println();
	
}
	public static void main(String[] args)
	{
		Bank_methods_with_constructor ob1=new Bank_methods_with_constructor(100,"vidya",10000);  //values passed to the constructer
		ob1.display();
		Bank_methods_with_constructor ob2=new Bank_methods_with_constructor(101,"rakesh",25000);
		ob2.display();
		Bank_methods_with_constructor ob3=new Bank_methods_with_constructor(102,"madhav",4000);
		ob3.display();
		Bank_methods_with_constructor ob4=new Bank_methods_with_constructor(103,"anna",25000);
		ob4.display();
		Bank_methods_with_constructor ob5=new Bank_methods_with_constructor(104,"robert",230000);
		ob5.display();

	}

}
