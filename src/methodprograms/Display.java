package methodprograms;

import java.util.Scanner;

public class Display {

	public static void main(String[] args)
	{
		Display ob=new Display();           //object is created for same class name
		ob.display();
		ob.deposit();

	}
 public void display()
 {
	 String s="SBI";
	 String s2="VIDYA RAKESH";
	 int Acc= 12345;
	 String Branch="NILAMBUR";
	 int accbalance=50000;
	 System.out.println("BANK NAME: "+s);
	 System.out.println("ACCOUNT HOLDER NAME: "+s2);
	 System.out.println("ACCOUNT NUMBER: "+Acc);
	 System.out.println("BANK BRANCH: "+Branch);
	 System.out.println("BALANCE: "+accbalance);
	 
	 
	 
	 
	}
 
 public void deposit()
 {
	 double balance=50000;
	 String s1 = "deposit",s2="withdrawal";
	 Scanner sc=new Scanner(System.in);
	 System.out.println("enter the action(deposit or withdrawal): ");
	 String s= sc.next();
	 if(s.equals(s1))
	 {
		 System.out.println("enter the amount: ");
		 double depamount=sc.nextDouble();
		 balance=balance+depamount;
		 System.out.println("total amount in account:  "+balance);
		 
	 }
	 else if(s.equals(s2))
	 {
		 System.out.println("enter the amount: ");
		 double withdrwamount=sc.nextDouble();
		 balance=balance-withdrwamount;
		 System.out.println("total amount in account:  "+balance);
	 }
	 
 }
}
