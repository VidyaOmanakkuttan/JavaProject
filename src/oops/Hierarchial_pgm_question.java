package oops;


	class member
	{
		String name;
		int age;
		int phonenum;
		String address;
		double salary;
		
		public void printdetails()
		{
			System.out.println("name: "+name);
			System.out.println("age: "+age);
			System.out.println("phone number: "+phonenum);
			System.out.println("address: "+address);
			System.out.println("salary: "+salary);
		}
		
	}
	
	
	class employee1 extends member
	{
		String spe ="testing";
		public void spec()
		{
			System.out.println("specialisation: "+spe);
		}
		
	}
	
	
	class manager extends member
	{
		String dept ="R&D";
		
		public void department()
		{
			System.out.println("department: "+dept);
		}
	}
	
	
	public class Hierarchial_pgm_question {
	public static void main(String[] args)
	{
		employee1 emp=new employee1();
		emp.name="rakesh";
		emp.age=35;
		emp.phonenum=674563728;
		emp.address="puthenveedu,nilambur";
		emp.salary=25000;
		
		
		manager mang=new manager();
		mang.name="arunima";
		mang.age=45;
		mang.phonenum=2345612;
		mang.address="malappuram";
		mang.salary=100000;
		
		
		emp.printdetails();
		emp.spec();
		System.out.println();
		System.out.println();
		
		mang.printdetails();
		mang.department();

	}

}
