package oops;

import java.util.Scanner;

interface Bank
{
	public void accDetails();
	public void AccBalance();
	public void deposit();
	public void withdraw();
	
}


class SBI implements Bank
{
	int accnum;
	String name;
	 double balance=50000;
	
	 Scanner sc=new Scanner(System.in);
	 

	@Override
	public void accDetails()
	{
		
		
		String s="SBI";
		 String s2="VIDYA RAKESH";
		 int Acc= 12345;
		 String Branch="NILAMBUR";
		 System.out.println("BANK NAME: "+s);
		 System.out.println("ACCOUNT HOLDER NAME: "+s2);
		 System.out.println("ACCOUNT NUMBER: "+Acc);
		 System.out.println("BANK BRANCH: "+Branch);
		
		
	}

	@Override
	public void AccBalance() 
	{
		
		System.out.println("Account balance: "+balance);
		
	}

	@Override
	public void deposit() 
	{
		
		 System.out.println("Enter the amount to deposit: ");
		 
			 double depamount=sc.nextDouble();
			 balance=balance+depamount;
			 System.out.println("Total account balance:  "+balance);
			 
		 
		 
		
	}

	@Override
	public void withdraw() 
	{
		 System.out.println("Enter the amount to withdraw: ");
		 
		 double withdraw=sc.nextDouble();
		 balance=balance-withdraw;
		 System.out.println("Total account balance:  "+balance);
		
	}
	
	
	
}

public class InterfacePgm3 {

	public static void main(String[] args)
	{
		SBI ob=new SBI();
		ob.accDetails();
		ob.AccBalance();
		ob.deposit();
		ob.withdraw();
		
		

	}

}
